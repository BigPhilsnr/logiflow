package com.logiflow.controller;

import com.logiflow.model.Inventory;
import com.logiflow.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
public class InventoryController {

    @Autowired
    private InventoryRepository inventoryRepository;

    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable Long id) {
        return inventoryRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Inventory createInventory(@Valid @RequestBody Inventory inventory) {
        return inventoryRepository.save(inventory);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateInventory(@PathVariable Long id, @Valid @RequestBody Inventory inventoryDetails) {
        return inventoryRepository.findById(id)
                .map(inventory -> {
                    inventory.setQuantity(inventoryDetails.getQuantity());
                    inventory.setMinStockLevel(inventoryDetails.getMinStockLevel());
                    inventory.setMaxStockLevel(inventoryDetails.getMaxStockLevel());
                    inventory.setLastUpdated(inventoryDetails.getLastUpdated());
                    inventory.setProduct(inventoryDetails.getProduct());
                    inventory.setWarehouse(inventoryDetails.getWarehouse());
                    return ResponseEntity.ok(inventoryRepository.save(inventory));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable Long id) {
        if (inventoryRepository.existsById(id)) {
            inventoryRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/product/{productId}")
    public List<Inventory> getInventoryByProduct(@PathVariable Long productId) {
        return inventoryRepository.findByProductId(productId);
    }

    @GetMapping("/warehouse/{warehouseId}")
    public List<Inventory> getInventoryByWarehouse(@PathVariable Long warehouseId) {
        return inventoryRepository.findByWarehouseId(warehouseId);
    }

    @GetMapping("/low-stock")
    public List<Inventory> getLowStockInventory() {
        return inventoryRepository.findByQuantityLessThanMinStockLevel();
    }
}