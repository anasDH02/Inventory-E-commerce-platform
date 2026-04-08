package com.ecommerce.inventory.modules.user.model;

import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

/**
 * @author {USER}
 **/

@Table("users")
@Data

public class User {
    @Id
    private Long id;

    private String email;

    @Column("password_hash")
    private String passwordHash;

    private String role;

    @CreatedDate
    @Column("created_at")
    private LocalDateTime createdAt;
}
