package com.ecommerce.inventory.modules.inventory.service;

import com.ecommerce.inventory.modules.inventory.model.Inventory;
import com.ecommerce.inventory.modules.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * @author {USER}
 **/
@Service
public class InventoryService {
    private final InventoryRepository inventoryRepository;


    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    public List<Inventory> getAllInventory() {
        return (List<Inventory>) inventoryRepository.findAll();
    }

    public Optional<Inventory> getInventoryById(Long id) {
        return inventoryRepository.findById(id);
    }

    public Optional<Inventory> getByProductId(Long productId) {
        return inventoryRepository.findByProductId(productId);
    }

    public Inventory createInventory(Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    public void deleteInventory(Long id) {
        inventoryRepository.deleteById(id);
    }

    public Inventory updateStock(Long productId, Integer quantity) {
        Optional<Inventory> existing = getByProductId(productId);

        if(existing.isPresent()) {
            Inventory inventory = existing.get();
            inventory.setQuantity(inventory.getQuantity() + quantity);
            return inventoryRepository.save(inventory);
        }

        else {
            Inventory newInv = new Inventory();
            newInv.setProductId(productId);
            newInv.setQuantity(quantity);
            newInv.setReserved(0);
            newInv.setReorderLevel(10);

            return inventoryRepository.save(newInv);
        }
    }
}
