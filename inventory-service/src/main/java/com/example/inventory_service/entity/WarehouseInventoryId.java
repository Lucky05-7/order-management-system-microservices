package com.example.inventory_service.entity;

import java.io.Serializable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class WarehouseInventoryId implements Serializable {

    private static final long serialVersionUID = 1L;

    private String sku;

    private String warehouse;

    public WarehouseInventoryId(String sku, String warehouse) {
        this.sku = sku;
        this.warehouse = warehouse;
    }
}