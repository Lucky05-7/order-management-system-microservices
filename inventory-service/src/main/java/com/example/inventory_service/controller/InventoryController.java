package com.example.inventory_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import com.example.inventory_service.dto.InventoryResponse;
import com.example.inventory_service.dto.ApiResponse;
import com.example.inventory_service.dto.ReceiveInventoryRequest;
import com.example.inventory_service.dto.ReserveInventoryRequest;
import com.example.inventory_service.service.InventoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/inventory")
@Tag(name = "Inventory Management")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }
    @Operation(summary = "Get All Inventory")
    @GetMapping
    public ResponseEntity<ApiResponse<List<InventoryResponse>>> getAllInventory() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Inventory fetched successfully",
                        inventoryService.getAllInventory()));
    }
    @Operation(summary = "Get Inventory By SKU")
    @GetMapping("/sku/{skuId}")
    public ResponseEntity<ApiResponse<List<InventoryResponse>>> getInventoryBySku(
            @PathVariable String skuId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Inventory fetched successfully",
                        inventoryService.getInventoryBySku(skuId)));
    }
    @Operation(summary = "Get Inventory By Warehouse")
    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<ApiResponse<List<InventoryResponse>>> getInventoryByWarehouse(
            @PathVariable String warehouseId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Inventory fetched successfully",
                        inventoryService.getInventoryByWarehouse(warehouseId)));
    }
    @Operation(summary = "Get Inventory By SKU And Warehouse")
    @GetMapping("/{skuId}/{warehouseId}")
    public ResponseEntity<ApiResponse<InventoryResponse>> getInventory(
            @PathVariable String skuId,
            @PathVariable String warehouseId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Inventory fetched successfully",
                        inventoryService.getInventory(skuId, warehouseId)));
    }
    @Operation(summary = "Receive Inventory")
    @PutMapping("/{skuId}/{warehouseId}/receive")
    public ResponseEntity<ApiResponse<Object>> receiveInventory(

            @PathVariable String skuId,
            @PathVariable String warehouseId,

            @Valid
            @RequestBody
            ReceiveInventoryRequest request) {

        inventoryService.receiveInventory(
                skuId,
                warehouseId,
                request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Inventory received successfully",
                        null));
    }
    @Operation(summary = "Reserve Inventory")
    @PostMapping("/{skuId}/{warehouseId}/reserve")
    public ResponseEntity<ApiResponse<Object>> reserveInventory(

            @PathVariable String skuId,
            @PathVariable String warehouseId,

            @Valid
            @RequestBody
            ReserveInventoryRequest request) {

        inventoryService.reserveInventory(
                skuId,
                warehouseId,
                request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Inventory reserved successfully",
                        null));
    }
    @Operation(summary = "Consume Reservation")
    @PostMapping("/consume/{reservationId}")
    public ResponseEntity<ApiResponse<Object>> consumeReservation(
            @PathVariable Long reservationId) {

        inventoryService.consumeReservation(reservationId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Reservation consumed successfully",
                        null));
    }
    @Operation(summary = "Release Reservation")
    @PostMapping("/release/{reservationId}")
    public ResponseEntity<ApiResponse<Object>> releaseReservation(
            @PathVariable Long reservationId) {

        inventoryService.releaseReservation(reservationId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Reservation released successfully",
                        null));
    }
    @PostMapping("/orders/{orderId}/consume")
    public ResponseEntity<ApiResponse<String>> consumeReservationsByOrder(
            @PathVariable String orderId) {

        inventoryService.consumeReservationsByOrder(orderId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Reservations consumed successfully",
                        "Order shipped"));
    }
}