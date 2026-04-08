package com.ecommerce.inventory.modules.inventory.controller;

import com.ecommerce.inventory.modules.inventory.model.Inventory;
import com.ecommerce.inventory.modules.inventory.service.InventoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author {USER}
 **/

@RestController
@RequestMapping("/api/inventory")
public class inventoryController {

    private final InventoryService inventoryService;

    public inventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }


    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable Long id) {
        return inventoryService.getInventoryById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/product/{productId})")
    public ResponseEntity<Inventory> getByProductId(@PathVariable Long productId) {
        return inventoryService.getByProductId(productId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Inventory> createInventory(@RequestBody Inventory inventory) {
        Inventory created = inventoryService.createInventory(inventory);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable Long id) {
        inventoryService.deleteInventory(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("product/{productId}/update")
    public ResponseEntity<Inventory> updateStock(@PathVariable Long productId, @RequestBody Integer quantity) {
        return ResponseEntity.ok(inventoryService.updateStock(productId,quantity));
    }
}
