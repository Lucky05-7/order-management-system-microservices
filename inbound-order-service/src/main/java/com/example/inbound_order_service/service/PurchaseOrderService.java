package com.example.inbound_order_service.service;

import java.util.List;
import com.example.inbound_order_service.dto.PurchaseOrderItemRequest;
import com.example.inbound_order_service.dto.PurchaseOrderItemResponse;
import com.example.inbound_order_service.dto.PurchaseOrderRequest;
import com.example.inbound_order_service.dto.PurchaseOrderResponse;
import com.example.inbound_order_service.dto.ReceiveGoodsRequest;
public interface PurchaseOrderService {

    PurchaseOrderResponse createPurchaseOrder(
            PurchaseOrderRequest request);

    List<PurchaseOrderResponse> getAllPurchaseOrders();

    PurchaseOrderResponse getPurchaseOrderById(Long purchaseOrderId);

    void cancelPurchaseOrder(Long purchaseOrderId);
    PurchaseOrderItemResponse addItem(
            Long purchaseOrderId,
            PurchaseOrderItemRequest request);

    List<PurchaseOrderItemResponse> getItems(
            Long purchaseOrderId);
    void receiveGoods(
            Long purchaseOrderItemId,
            ReceiveGoodsRequest request);
}