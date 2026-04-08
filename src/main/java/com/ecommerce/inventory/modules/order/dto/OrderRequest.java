package com.ecommerce.inventory.modules.order.dto;

import com.ecommerce.inventory.modules.order.model.OrderItem;
import lombok.Data;

import java.util.List;

/**
 * @author {USER}
 **/
@Data
public class OrderRequest {
    private Long userId;
    private List<OrderItem> items;
    private String shippingAddress;
}
