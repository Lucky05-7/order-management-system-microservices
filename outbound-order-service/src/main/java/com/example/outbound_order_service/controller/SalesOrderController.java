package com.example.outbound_order_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.outbound_order_service.dto.ApiResponse;
import com.example.outbound_order_service.dto.SalesOrderItemRequest;
import com.example.outbound_order_service.dto.SalesOrderItemResponse;
import com.example.outbound_order_service.dto.SalesOrderRequest;
import com.example.outbound_order_service.dto.SalesOrderResponse;
import com.example.outbound_order_service.service.SalesOrderService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sales-orders")
@Validated
public class SalesOrderController {

    private final SalesOrderService salesOrderService;

    public SalesOrderController(SalesOrderService salesOrderService) {
        this.salesOrderService = salesOrderService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SalesOrderResponse>> createSalesOrder(
            @Valid @RequestBody SalesOrderRequest request) {

        SalesOrderResponse response =
                salesOrderService.createSalesOrder(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Sales Order created successfully",
                        response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<SalesOrderResponse>>> getAllSalesOrders() {

        List<SalesOrderResponse> response =
                salesOrderService.getAllSalesOrders();

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Sales Orders fetched successfully",
                        response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<SalesOrderResponse>> getSalesOrderById(
            @PathVariable Long id) {

        SalesOrderResponse response =
                salesOrderService.getSalesOrderById(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Sales Order fetched successfully",
                        response));
    }

    @PostMapping("/{id}/items")
    public ResponseEntity<ApiResponse<SalesOrderItemResponse>> addItem(
            @PathVariable Long id,
            @Valid @RequestBody SalesOrderItemRequest request) {

        SalesOrderItemResponse response =
                salesOrderService.addItem(id, request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Item added successfully",
                        response));
    }

    @GetMapping("/{id}/items")
    public ResponseEntity<ApiResponse<List<SalesOrderItemResponse>>> getItems(
            @PathVariable Long id) {

        List<SalesOrderItemResponse> response =
                salesOrderService.getItems(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Items fetched successfully",
                        response));
    }
    @PostMapping("/{id}/reserve")
    public ResponseEntity<ApiResponse<String>> reserveOrder(
            @PathVariable Long id) {
    	System.out.println("Reserve endpoint called for Order ID = " + id);
        salesOrderService.reserveOrder(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Inventory reserved successfully",
                        "Order reserved successfully"));
    }
    @PostMapping("/{id}/ship")
    public ResponseEntity<ApiResponse<String>> shipOrder(
            @PathVariable Long id) {

        salesOrderService.shipOrder(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Order shipped successfully",
                        "Shipment completed"));
    }

}