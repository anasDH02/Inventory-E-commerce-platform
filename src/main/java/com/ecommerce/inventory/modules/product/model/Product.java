package com.ecommerce.inventory.modules.product.model;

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

@Table("products")
@Data

public class Product {
    @Id
    private Long id;
    private String name;
    private String description;

    @Column("price")
    private BigDecimal price;

    @Column("category_id")
    private Long categoryId;

    @Column("sku")
    private String sku;

    @Column("image_url")
    private String imageUrl;

    @CreatedDate
    @Column("created_at")
    private LocalDateTime createdAt;

    @CreatedDate
    @Column("updated_at")
    private LocalDateTime updatedAt;
}
