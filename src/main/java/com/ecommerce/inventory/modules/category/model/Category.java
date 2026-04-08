package com.ecommerce.inventory.modules.category.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

/**
 * @author {USER}
 **/

@Table("categories")
@Data
public class Category {
    @Id
    private Long id;
    private String name;
    private String description;

    @CreatedDate
    @Column("created_at")
    private LocalDateTime createdAt;
}
