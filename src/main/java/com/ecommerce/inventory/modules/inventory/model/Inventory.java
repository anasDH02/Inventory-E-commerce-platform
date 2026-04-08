package com.ecommerce.inventory.modules.inventory.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

/**
 * @author {USER}
 **/

@Table("inventory")
@Data

public class Inventory {
    @Id
    private Long id;

    @Column("product_id")
    private Long productId;

    private Integer quantity;
    private Integer reserved;

    @Column("reorder_level")
    private Integer reorderLevel;

    @CreatedDate
    @Column("updated_at")
    private LocalDateTime updatedAt;


    public Integer getAvailableStock() {
        return quantity - reserved;
    }
}
