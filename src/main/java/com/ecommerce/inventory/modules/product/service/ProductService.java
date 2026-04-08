package com.ecommerce.inventory.modules.product.service;

import com.ecommerce.inventory.modules.product.model.Product;
import com.ecommerce.inventory.modules.product.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * @author {USER}
 **/
@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return (List<Product>) productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    public Optional<Product> getProductBySku(String sku) {
        return productRepository.findBySku(sku);
    }

    public Product createProduct(Product p) {
       if(p.getSku() != null) {
           Optional<Product> existing = getProductBySku(p.getSku());
           if(existing.isPresent()) {
               throw new RuntimeException("Product with SKU " + p.getSku() + "already exists");
           }
       }
        return productRepository.save(p);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}


