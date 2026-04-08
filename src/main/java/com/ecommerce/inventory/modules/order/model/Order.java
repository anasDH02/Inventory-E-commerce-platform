package com.ecommerce.inventory.modules.order.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @author {USER}
 **/

@Table("orders")
@Data

public class Order {
    @Id
    private Long id;

    @Column("user_id")
    private Long userId;

    private String status;

    @Column("total_amount")
    private BigDecimal totalAmount;

    @Column("order_date")
    private LocalDateTime orderDate;

    @Column("shipping_address")
    private String shippingAddress;

    @CreatedDate
    @Column("created_at")
    private LocalDateTime createdAt;

}
