package com.ecommerce.inventory.modules.inventory.repository;

import com.ecommerce.inventory.modules.inventory.model.Inventory;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * @author {USER}
 **/

@Repository
public interface InventoryRepository extends CrudRepository<Inventory,Long> {
    public Optional<Inventory> findByProductId(Long productId);
}
