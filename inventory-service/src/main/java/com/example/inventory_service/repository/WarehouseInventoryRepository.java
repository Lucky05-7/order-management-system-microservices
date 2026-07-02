package com.example.inventory_service.repository;

import java.util.Optional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventory_service.entity.Warehouse;
import com.example.inventory_service.entity.WarehouseInventory;
import com.example.inventory_service.entity.WarehouseInventoryId;
import com.example.inventory_service.entity.Sku;

@Repository
public interface WarehouseInventoryRepository
        extends JpaRepository<WarehouseInventory, WarehouseInventoryId> {

    Optional<WarehouseInventory> findBySkuAndWarehouse(
            Sku sku,
            Warehouse warehouse);

    List<WarehouseInventory> findBySku(Sku sku);

    List<WarehouseInventory> findByWarehouse(Warehouse warehouse);
}