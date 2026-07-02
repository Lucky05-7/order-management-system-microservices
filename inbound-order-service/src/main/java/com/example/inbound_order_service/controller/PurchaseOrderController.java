package com.example.inbound_order_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.inbound_order_service.dto.ApiResponse;
import com.example.inbound_order_service.dto.PurchaseOrderItemRequest;
import com.example.inbound_order_service.dto.PurchaseOrderItemResponse;
import com.example.inbound_order_service.dto.PurchaseOrderRequest;
import com.example.inbound_order_service.dto.PurchaseOrderResponse;
import com.example.inbound_order_service.dto.ReceiveGoodsRequest;
import com.example.inbound_order_service.service.PurchaseOrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/purchase-orders")
@Validated
@Tag(name = "Purchase Order Management")
public class PurchaseOrderController {

    private final PurchaseOrderService purchaseOrderService;

    public PurchaseOrderController(
            PurchaseOrderService purchaseOrderService) {

        this.purchaseOrderService = purchaseOrderService;
    }

    @Operation(
            summary = "Create Purchase Order",
            description = "Creates a new purchase order for a supplier."
    )
    @PostMapping
    public ResponseEntity<ApiResponse<PurchaseOrderResponse>> createPurchaseOrder(
            @Valid @RequestBody PurchaseOrderRequest request) {

        PurchaseOrderResponse response =
                purchaseOrderService.createPurchaseOrder(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Purchase Order created successfully",
                        response));
    }
    @Operation(
            summary = "Add Item to Purchase Order",
            description = "Adds a new SKU item to an existing purchase order."
    )
    @PostMapping("/{purchaseOrderId}/items")
    public ResponseEntity<ApiResponse<PurchaseOrderItemResponse>> addItem(

            @PathVariable Long purchaseOrderId,

            @Valid
            @RequestBody
            PurchaseOrderItemRequest request) {

        PurchaseOrderItemResponse response =
                purchaseOrderService.addItem(
                        purchaseOrderId,
                        request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(
                        true,
                        "Item added successfully",
                        response));
    }
    @Operation(
            summary = "Get All Purchase Orders",
            description = "Retrieves all purchase orders available in the system."
    )
    @GetMapping
    public ResponseEntity<ApiResponse<List<PurchaseOrderResponse>>> getAllPurchaseOrders() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Purchase Orders fetched successfully",
                        purchaseOrderService.getAllPurchaseOrders()));
    }

    @Operation(
            summary = "Get Purchase Order By ID",
            description = "Retrieves a specific purchase order using its unique ID."
    )
    @GetMapping("/{purchaseOrderId}")
    public ResponseEntity<ApiResponse<PurchaseOrderResponse>> getPurchaseOrderById(
            @PathVariable Long purchaseOrderId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Purchase Order fetched successfully",
                        purchaseOrderService.getPurchaseOrderById(purchaseOrderId)));
    }
    @Operation(
            summary = "Get Purchase Order Items",
            description = "Retrieves all items belonging to a specific purchase order."
    )
    @GetMapping("/{purchaseOrderId}/items")
    public ResponseEntity<ApiResponse<List<PurchaseOrderItemResponse>>> getItems(

            @PathVariable Long purchaseOrderId) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Purchase Order Items fetched successfully",
                        purchaseOrderService.getItems(
                                purchaseOrderId)));
    }
    @Operation(
            summary = "Receive Goods",
            description = "Receives goods for a purchase order item, records the receipt, updates the received quantity, and synchronizes inventory with the Inventory Service."
    )
    @PostMapping("/items/{purchaseOrderItemId}/receive")
    public ResponseEntity<ApiResponse<Object>> receiveGoods(

            @PathVariable Long purchaseOrderItemId,

            @Valid
            @RequestBody
            ReceiveGoodsRequest request) {

        purchaseOrderService.receiveGoods(
                purchaseOrderItemId,
                request);

        return ResponseEntity.ok(

                new ApiResponse<>(

                        true,

                        "Goods received successfully",

                        null

                )

        );

    }
    @Operation(
            summary = "Cancel Purchase Order",
            description = "Cancels an existing purchase order if it has not been fully received."
    )
    @PutMapping("/{purchaseOrderId}/cancel")
    public ResponseEntity<ApiResponse<Object>> cancelPurchaseOrder(
            @PathVariable Long purchaseOrderId) {

        purchaseOrderService.cancelPurchaseOrder(purchaseOrderId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Purchase Order cancelled successfully",
                        null));
    }
}
