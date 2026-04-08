package com.ecommerce.inventory.modules.product.controller;

import com.ecommerce.inventory.modules.product.model.Product;
import com.ecommerce.inventory.modules.product.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * @author {USER}
 **/

@RestController
@RequestMapping("/api/products")

public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }


    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return productService.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product p) {
        Product created = productService.createProduct(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product productDetails) {
        Optional<Product> existingProduct = productService.getProductById(id);
        if(existingProduct.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        Product p = existingProduct.get();
        p.setName(productDetails.getName());
        p.setDescription(productDetails.getDescription());
        p.setPrice(productDetails.getPrice());
        p.setCategoryId(productDetails.getCategoryId());
        p.setSku(productDetails.getSku());
        p.setImageUrl(productDetails.getImageUrl());
        p.setCreatedAt(productDetails.getCreatedAt());
        p.setUpdatedAt(productDetails.getUpdatedAt());

        return ResponseEntity.ok(productService.createProduct(p));

    }

}
