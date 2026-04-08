package com.ecommerce.inventory.modules.user.controller;

import com.ecommerce.inventory.modules.user.dto.AuthRequest;
import com.ecommerce.inventory.modules.user.model.User;
import com.ecommerce.inventory.modules.user.service.UserService;
import com.ecommerce.inventory.util.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * @author {USER}
 **/

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;
    private final JwtUtil jwtUtil;


    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public ResponseEntity<Map<String,String>> register(@RequestBody AuthRequest request){
        try {
            User user = userService.register(request.getEmail(), request.getPassword());
            return ResponseEntity.ok(Map.of("message", "User registered successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }

    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@RequestBody AuthRequest request){
        return userService.findByEmail(request.getEmail())
                .map(user -> {
                    if(userService.validatePassword(request.getPassword(), user.getPasswordHash())) {
                        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
                        return ResponseEntity.ok(Map.of("token",token, "role", user.getRole()));
                    }
                    return ResponseEntity.badRequest().body(Map.of("error","Invalid password"));
                })
                .orElse(ResponseEntity.badRequest().body(Map.of("error","User not found")));
    }
}
