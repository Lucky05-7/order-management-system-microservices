package com.example.outbound_order_service.service.impl;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.outbound_order_service.client.InventoryClient;
import com.example.outbound_order_service.enums.OrderStatus;
import com.example.outbound_order_service.dto.SalesOrderItemRequest;
import com.example.outbound_order_service.dto.SalesOrderItemResponse;
import com.example.outbound_order_service.dto.SalesOrderRequest;
import com.example.outbound_order_service.dto.SalesOrderResponse;
import com.example.outbound_order_service.entity.SalesOrder;
import com.example.outbound_order_service.entity.SalesOrderItem;
import com.example.outbound_order_service.repository.SalesOrderItemRepository;
import com.example.outbound_order_service.repository.SalesOrderRepository;
import com.example.outbound_order_service.service.SalesOrderService;
import com.example.outbound_order_service.exception.ResourceNotFoundException;

@Service
public class SalesOrderServiceImpl implements SalesOrderService {
	private final SalesOrderRepository salesOrderRepository;

	private final SalesOrderItemRepository salesOrderItemRepository;

	private final InventoryClient inventoryClient;
	
	public SalesOrderServiceImpl(
	        SalesOrderRepository salesOrderRepository,
	        SalesOrderItemRepository salesOrderItemRepository,
	        InventoryClient inventoryClient) {

	    this.salesOrderRepository = salesOrderRepository;
	    this.salesOrderItemRepository = salesOrderItemRepository;
	    this.inventoryClient = inventoryClient;
	}
	    @Override
	    public SalesOrderResponse createSalesOrder(
	            SalesOrderRequest request) {

	        SalesOrder salesOrder = new SalesOrder();

	        salesOrder.setCustomerName(
	                request.getCustomerName());

	        salesOrder = salesOrderRepository.save(
	                salesOrder);

	        SalesOrderResponse response =
	                new SalesOrderResponse();

	        response.setSalesOrderId(
	                salesOrder.getSalesOrderId());

	        response.setCustomerName(
	                salesOrder.getCustomerName());

	        response.setStatus(
	                salesOrder.getStatus());

	        response.setCreatedAt(
	                salesOrder.getCreatedAt());

	        return response;
	    }
	    @Override
	    public List<SalesOrderResponse> getAllSalesOrders() {

	        List<SalesOrder> orders =
	                salesOrderRepository.findAll();

	        List<SalesOrderResponse> responses =
	                new java.util.ArrayList<>();

	        for (SalesOrder order : orders) {

	            SalesOrderResponse response =
	                    new SalesOrderResponse();

	            response.setSalesOrderId(order.getSalesOrderId());
	            response.setCustomerName(order.getCustomerName());
	            response.setStatus(order.getStatus());
	            response.setCreatedAt(order.getCreatedAt());

	            responses.add(response);
	        }

	        return responses;
	    }
	    @Override
	    public SalesOrderResponse getSalesOrderById(
	            Long salesOrderId) {

	        SalesOrder order =
	                salesOrderRepository.findById(salesOrderId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Sales Order not found"));

	        SalesOrderResponse response =
	                new SalesOrderResponse();

	        response.setSalesOrderId(order.getSalesOrderId());
	        response.setCustomerName(order.getCustomerName());
	        response.setStatus(order.getStatus());
	        response.setCreatedAt(order.getCreatedAt());

	        return response;
	    }
	    @Override
	    public SalesOrderItemResponse addItem(
	            Long salesOrderId,
	            SalesOrderItemRequest request) {

	        SalesOrder order =
	                salesOrderRepository.findById(salesOrderId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Sales Order not found"));

	        SalesOrderItem item = new SalesOrderItem();

	        item.setSalesOrder(order);
	        item.setSkuId(request.getSkuId());
	        item.setWarehouseId(request.getWarehouseId());
	        item.setOrderedQuantity(request.getOrderedQuantity());

	        item = salesOrderItemRepository.save(item);

	        SalesOrderItemResponse response =
	                new SalesOrderItemResponse();

	        response.setSalesOrderItemId(item.getSalesOrderItemId());
	        response.setSkuId(item.getSkuId());
	        response.setWarehouseId(item.getWarehouseId());
	        response.setOrderedQuantity(item.getOrderedQuantity());

	        return response;
	    }
	    @Override
	    public List<SalesOrderItemResponse> getItems(
	            Long salesOrderId) {

	        SalesOrder order =
	                salesOrderRepository.findById(salesOrderId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Sales Order not found"));

	        List<SalesOrderItem> items =
	                salesOrderItemRepository.findBySalesOrder(order);

	        List<SalesOrderItemResponse> responses =
	                new java.util.ArrayList<>();

	        for (SalesOrderItem item : items) {

	            SalesOrderItemResponse response =
	                    new SalesOrderItemResponse();

	            response.setSalesOrderItemId(item.getSalesOrderItemId());
	            response.setSkuId(item.getSkuId());
	            response.setWarehouseId(item.getWarehouseId());
	            response.setOrderedQuantity(item.getOrderedQuantity());

	            responses.add(response);
	        }

	        return responses;
	    }
	    @Override
	    public void reserveOrder(Long salesOrderId) {
	    	System.out.println("reserveOrder() entered");
	        SalesOrder order = salesOrderRepository.findById(salesOrderId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Sales Order not found"));

	        List<SalesOrderItem> items =
	                salesOrderItemRepository.findBySalesOrder(order);

	        for (SalesOrderItem item : items) {

	        	inventoryClient.reserveInventory(
	        	        item.getSkuId(),
	        	        item.getWarehouseId(),
	        	        item.getOrderedQuantity(),
	        	        salesOrderId);

	        }

	        order.setStatus(OrderStatus.RESERVED);

	        salesOrderRepository.save(order);
	    }
	    @Override
	    public void shipOrder(Long salesOrderId) {

	        SalesOrder order = salesOrderRepository.findById(salesOrderId)
	                .orElseThrow(() ->
	                        new ResourceNotFoundException(
	                                "Sales Order not found"));

	        inventoryClient.consumeReservationsByOrder(salesOrderId);

	        order.setStatus(OrderStatus.SHIPPED);

	        salesOrderRepository.save(order);
	    }
	    
}
