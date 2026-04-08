package com.ecommerce.inventory.modules.order.service;

import com.ecommerce.inventory.modules.inventory.model.Inventory;
import com.ecommerce.inventory.modules.inventory.repository.InventoryRepository;
import com.ecommerce.inventory.modules.order.model.Order;
import com.ecommerce.inventory.modules.order.model.OrderItem;
import com.ecommerce.inventory.modules.order.repository.OrderItemRepository;
import com.ecommerce.inventory.modules.order.repository.OrderRepository;
import com.ecommerce.inventory.modules.product.model.Product;
import com.ecommerce.inventory.modules.product.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final InventoryRepository inventoryRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository,
                        OrderItemRepository orderItemRepository,
                        InventoryRepository inventoryRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.inventoryRepository = inventoryRepository;
        this.productRepository = productRepository;
    }

    public List<Order> getAllOrders() {
        return (List<Order>) orderRepository.findAll();
    }

    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    public List<OrderItem> getOrderItems(Long orderId) {
        return orderItemRepository.findByOrderId(orderId);
    }


    @Transactional
    public Order createOrder(Long userId, List<OrderItem> items, String shippingAddress) {
        // Check stock availability
        for (OrderItem item : items) {
            Optional<Inventory> inventory = inventoryRepository.findByProductId(item.getProductId());
            if (inventory.isEmpty()) {
                throw new RuntimeException("Product " + item.getProductId() + " not found in inventory");
            }

            Inventory inv = inventory.get();
            int available = inv.getQuantity() - inv.getReserved();

            if (available < item.getQuantity()) {
                throw new RuntimeException("Insufficient stock for product " + item.getProductId() +
                        ". Available: " + available + ", Requested: " + item.getQuantity());
            }
        }

        // Calculate total and reserve stock
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (OrderItem item : items) {
            Optional<Product> productOpt = productRepository.findById(item.getProductId());
            if (productOpt.isEmpty()) continue;

            Product product = productOpt.get();
            item.setUnitPrice(product.getPrice());
            item.setSubtotal(product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
            totalAmount = totalAmount.add(item.getSubtotal());

            // Reserve stock
            Inventory inv = inventoryRepository.findByProductId(item.getProductId()).get();
            inv.setReserved(inv.getReserved() + item.getQuantity());
            inventoryRepository.save(inv);
        }

        // Create order
        Order order = new Order();
        order.setUserId(userId);
        order.setStatus("PENDING");
        order.setTotalAmount(totalAmount);
        order.setShippingAddress(shippingAddress);
        order.setOrderDate(LocalDateTime.now());
        order = orderRepository.save(order);

        // Save order items
        for (OrderItem item : items) {
            item.setOrderId(order.getId());
            orderItemRepository.save(item);
        }

        return order;
    }

    @Transactional
    public void deleteOrder(Long id) {
        // First, release reserved stock
        List<OrderItem> items = (List<OrderItem>) orderItemRepository.findByOrderId(id);
        for (OrderItem item : items) {
            Optional<Inventory> invOpt = inventoryRepository.findByProductId(item.getProductId());
            if (invOpt.isPresent()) {
                Inventory inv = invOpt.get();
                inv.setReserved(Math.max(0, inv.getReserved() - item.getQuantity()));
                inventoryRepository.save(inv);
            }
        }
        orderRepository.deleteById(id);
    }

    public Order updateOrderStatus(Long orderId, String status) {
        Optional<Order> existing = orderRepository.findById(orderId);
        if (existing.isEmpty()) {
            throw new RuntimeException("Order not found: " + orderId);
        }
        Order order = existing.get();
        order.setStatus(status);
        return orderRepository.save(order);
    }
}
