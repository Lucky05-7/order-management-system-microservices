package com.example.inventory_service.mapper;

import com.example.inventory_service.dto.InventoryResponse;
import com.example.inventory_service.entity.WarehouseInventory;

public class InventoryMapper {

    private InventoryMapper() {
    }

    public static InventoryResponse toResponse(
            WarehouseInventory inventory) {

        InventoryResponse response = new InventoryResponse();

        response.setSkuId(
                inventory.getSku().getSkuId());

        response.setProductName(
                inventory.getSku().getProductName());

        response.setWarehouseId(
                inventory.getWarehouse().getWarehouseId());

        response.setWarehouseName(
                inventory.getWarehouse().getWarehouseName());

        response.setAvailableQuantity(
                inventory.getAvailableQuantity());

        response.setReservedQuantity(
                inventory.getReservedQuantity());

        return response;
    }
}