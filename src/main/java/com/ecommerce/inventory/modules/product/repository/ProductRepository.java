package com.ecommerce.inventory.modules.product.repository;

import com.ecommerce.inventory.modules.product.model.Product;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author {USER}
 **/
@Repository
public interface ProductRepository extends CrudRepository<Product,Long> {
    Optional<Product> findBySku(String sku);
}
