package com.example.inventory_service.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "warehouse_inventory")
@IdClass(WarehouseInventoryId.class)
public class WarehouseInventory {

    @ManyToOne
    @JoinColumn(name = "sku_id", nullable = false)
    @jakarta.persistence.Id
    private Sku sku;

    @ManyToOne
    @JoinColumn(name = "warehouse_id", nullable = false)
    @jakarta.persistence.Id
    private Warehouse warehouse;

    @Column(nullable = false)
    private Integer availableQuantity = 0;

    @Column(nullable = false)
    private Integer reservedQuantity = 0;
}