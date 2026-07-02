package com.example.inventory_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.inventory_service.dto.ApiResponse;
import com.example.inventory_service.dto.WarehouseRequest;
import com.example.inventory_service.dto.WarehouseResponse;
import com.example.inventory_service.service.WarehouseService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/warehouses")
@Validated
@Tag(name = "Warehouse Management", description = "APIs for managing warehouses")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @Operation(summary = "Create Warehouse")
    @PostMapping
    public ResponseEntity<ApiResponse<WarehouseResponse>> createWarehouse(
            @Valid @RequestBody WarehouseRequest request) {

        WarehouseResponse response = warehouseService.createWarehouse(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true,
                        "Warehouse created successfully",
                        response));
    }

    @Operation(summary = "Get All Warehouses")
    @GetMapping
    public ResponseEntity<ApiResponse<List<WarehouseResponse>>> getAllWarehouses() {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Warehouse list fetched successfully",
                        warehouseService.getAllWarehouses()));
    }

    @Operation(summary = "Get Warehouse By ID")
    @GetMapping("/{warehouseId}")
    public ResponseEntity<ApiResponse<WarehouseResponse>> getWarehouseById(
            @PathVariable String warehouseId) {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Warehouse fetched successfully",
                        warehouseService.getWarehouseById(warehouseId)));
    }

    @Operation(summary = "Update Warehouse")
    @PutMapping("/{warehouseId}")
    public ResponseEntity<ApiResponse<WarehouseResponse>> updateWarehouse(
            @PathVariable String warehouseId,
            @Valid @RequestBody WarehouseRequest request) {

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Warehouse updated successfully",
                        warehouseService.updateWarehouse(warehouseId, request)));
    }

    @Operation(summary = "Delete Warehouse")
    @DeleteMapping("/{warehouseId}")
    public ResponseEntity<ApiResponse<Object>> deleteWarehouse(
            @PathVariable String warehouseId) {

        warehouseService.deleteWarehouse(warehouseId);

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "Warehouse deleted successfully",
                        null));
    }
}