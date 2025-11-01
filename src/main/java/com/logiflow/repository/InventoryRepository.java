package com.logiflow.repository;

import com.logiflow.model.Inventory;
import com.logiflow.model.Product;
import com.logiflow.model.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {
    Optional<Inventory> findByProductAndWarehouse(Product product, Warehouse warehouse);
    List<Inventory> findByProductId(Long productId);
    List<Inventory> findByWarehouseId(Long warehouseId);
    
    @Query("SELECT i FROM Inventory i WHERE i.quantity < i.minStockLevel")
    List<Inventory> findByQuantityLessThanMinStockLevel();
}