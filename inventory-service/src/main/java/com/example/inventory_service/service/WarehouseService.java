package com.example.inventory_service.service;

import java.util.List;

import com.example.inventory_service.dto.WarehouseRequest;
import com.example.inventory_service.dto.WarehouseResponse;

public interface WarehouseService {

    WarehouseResponse createWarehouse(WarehouseRequest request);

    List<WarehouseResponse> getAllWarehouses();

    WarehouseResponse getWarehouseById(String warehouseId);

    WarehouseResponse updateWarehouse(String warehouseId,
                                      WarehouseRequest request);

    void deleteWarehouse(String warehouseId);
}