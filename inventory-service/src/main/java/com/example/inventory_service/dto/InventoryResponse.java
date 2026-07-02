package com.example.inventory_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryResponse {

    private String skuId;
    private String productName;

    private String warehouseId;
    private String warehouseName;

    private Integer availableQuantity;
    private Integer reservedQuantity;
}