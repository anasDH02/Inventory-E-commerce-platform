package com.ecommerce.inventory.modules.order.repository;

import com.ecommerce.inventory.modules.order.model.Order;
import com.ecommerce.inventory.modules.order.model.OrderItem;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * @author {USER}
 **/

@Repository
public interface OrderItemRepository extends CrudRepository<OrderItem,Long> {
     List<OrderItem> findByOrderId(Long orderId);
}
