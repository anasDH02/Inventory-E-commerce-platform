package com.ecommerce.inventory.util;

import com.ecommerce.inventory.config.JwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.validation.Valid;
import lombok.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * @author {ANAS}
 **/

@Component
public class JwtUtil {

   private final JwtConfig jwtConfig;

    public JwtUtil(JwtConfig jwtConfig) {
        this.jwtConfig = jwtConfig;
    }

    // create a secret key from my configuration to sign the token.
    private SecretKey getSigninKey(){
        return Keys.hmacShaKeyFor(jwtConfig.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    // generate a token
    public String generateToken(String email, String role) {
        return Jwts.builder()           //Start building token
                .subject(email)         // WHO: user's email
                .claim("role",role)    //user's role
                .issuedAt(new Date())     //when : created
                .expiration(new Date(System.currentTimeMillis() + jwtConfig.getExpiration())) // when: expiration
                .signWith(getSigninKey())   //seal: sign with secret
                .compact();   //Package: convert to string

    }

    private Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigninKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public String extractEmail(String token) {
        return extractClaims(token).getSubject();
    }

    public String extractRole(String token) {
        return extractClaims(token).get("role", String.class);
    }

    public boolean validateToken(String token) {
        try {
            Claims claims = extractClaims(token);
            return !claims.getExpiration().before(new Date());
        } catch (Exception e) {
            return false;
        }
    }

}
