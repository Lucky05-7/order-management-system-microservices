package com.example.inventory_service.service;

import com.example.inventory_service.dto.ReceiveInventoryRequest;
import com.example.inventory_service.dto.ReserveInventoryRequest;
import java.util.List;
import com.example.inventory_service.dto.InventoryResponse;
public interface InventoryService {

    void receiveInventory(
            String skuId,
            String warehouseId,
            ReceiveInventoryRequest request);

    void reserveInventory(
            String skuId,
            String warehouseId,
            ReserveInventoryRequest request);

    void releaseReservation(Long reservationId);
    void consumeReservationsByOrder(String orderId);
    void consumeReservation(Long reservationId);
    List<InventoryResponse> getAllInventory();

    InventoryResponse getInventory(String skuId, String warehouseId);

    List<InventoryResponse> getInventoryBySku(String skuId);

    List<InventoryResponse> getInventoryByWarehouse(String warehouseId);
}