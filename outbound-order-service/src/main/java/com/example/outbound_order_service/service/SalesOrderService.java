package com.example.outbound_order_service.service;

import java.util.List;

import com.example.outbound_order_service.dto.SalesOrderItemRequest;
import com.example.outbound_order_service.dto.SalesOrderItemResponse;
import com.example.outbound_order_service.dto.SalesOrderRequest;
import com.example.outbound_order_service.dto.SalesOrderResponse;

public interface SalesOrderService {

    SalesOrderResponse createSalesOrder(
            SalesOrderRequest request);

    List<SalesOrderResponse> getAllSalesOrders();

    SalesOrderResponse getSalesOrderById(
            Long salesOrderId);

    SalesOrderItemResponse addItem(
            Long salesOrderId,
            SalesOrderItemRequest request);

    List<SalesOrderItemResponse> getItems(
            Long salesOrderId);
    void reserveOrder(Long salesOrderId);
    void shipOrder(Long salesOrderId);
}