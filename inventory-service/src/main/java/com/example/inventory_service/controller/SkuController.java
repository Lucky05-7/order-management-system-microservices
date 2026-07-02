package com.example.inventory_service.controller;

import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.inventory_service.dto.ApiResponse;
import com.example.inventory_service.dto.SkuRequest;
import com.example.inventory_service.dto.SkuResponse;
import com.example.inventory_service.service.SkuService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/skus")
@Validated
@Tag(name = "SKU Management", description = "APIs for managing product SKUs")
public class SkuController {

    private final SkuService skuService;

    public SkuController(SkuService skuService) {
        this.skuService = skuService;
    }

    @Operation(summary = "Create a new SKU")
    @PostMapping
    public ResponseEntity<ApiResponse<SkuResponse>> createSku(
            @Valid @RequestBody SkuRequest request) {

        SkuResponse response = skuService.createSku(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(true,
                        "SKU created successfully",
                        response));
    }

    @Operation(summary = "Get all SKUs")
    @GetMapping
    public ResponseEntity<ApiResponse<List<SkuResponse>>> getAllSkus() {

        List<SkuResponse> response = skuService.getAllSkus();

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "SKU list fetched successfully",
                        response));
    }

    @Operation(summary = "Get SKU by ID")
    @GetMapping("/{skuId}")
    public ResponseEntity<ApiResponse<SkuResponse>> getSkuById(
            @PathVariable String skuId) {

        SkuResponse response = skuService.getSkuById(skuId);

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "SKU fetched successfully",
                        response));
    }

    @Operation(summary = "Update SKU")
    @PutMapping("/{skuId}")
    public ResponseEntity<ApiResponse<SkuResponse>> updateSku(
            @PathVariable String skuId,
            @Valid @RequestBody SkuRequest request) {

        SkuResponse response = skuService.updateSku(skuId, request);

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "SKU updated successfully",
                        response));
    }

    @Operation(summary = "Delete SKU")
    @DeleteMapping("/{skuId}")
    public ResponseEntity<ApiResponse<Object>> deleteSku(
            @PathVariable String skuId) {

        skuService.deleteSku(skuId);

        return ResponseEntity.ok(
                new ApiResponse<>(true,
                        "SKU deleted successfully",
                        null));
    }
}