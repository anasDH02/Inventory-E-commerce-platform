package com.ecommerce.inventory.modules.order.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

/**
 * @author {USER}
 **/
@Table("order_items")
@Data

public class OrderItem {
    @Id
    private Long id;

    @Column("order_id")
    private Long orderId;

    @Column("product_id")
    private Long productId;

    private Integer quantity;

    @Column("unit_price")
    private BigDecimal unitPrice;

    private BigDecimal subtotal;
}
