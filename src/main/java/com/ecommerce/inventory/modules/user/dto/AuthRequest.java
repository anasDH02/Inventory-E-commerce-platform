package com.ecommerce.inventory.modules.user.dto;

import lombok.Data;

/**
 * @author {USER}
 **/
@Data
public class AuthRequest {
    private String email;
    private String password;
}
