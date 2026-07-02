package com.example.inbound_order_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import com.example.inbound_order_service.exception.InvalidReceiptException;
import org.springframework.stereotype.Service;
import com.example.inbound_order_service.client.InventoryClient;
import com.example.inbound_order_service.dto.ReceiveGoodsRequest;
import com.example.inbound_order_service.entity.GoodsReceipt;
import com.example.inbound_order_service.repository.GoodsReceiptRepository;
import com.example.inbound_order_service.dto.PurchaseOrderItemRequest;
import com.example.inbound_order_service.dto.PurchaseOrderItemResponse;
import com.example.inbound_order_service.dto.PurchaseOrderRequest;
import com.example.inbound_order_service.dto.PurchaseOrderResponse;
import com.example.inbound_order_service.entity.PurchaseOrder;
import com.example.inbound_order_service.entity.PurchaseOrderItem;
import com.example.inbound_order_service.enums.PurchaseOrderStatus;
import com.example.inbound_order_service.exception.ResourceNotFoundException;
import com.example.inbound_order_service.repository.PurchaseOrderItemRepository;
import com.example.inbound_order_service.repository.PurchaseOrderRepository;
import com.example.inbound_order_service.service.PurchaseOrderService;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
@Transactional
public class PurchaseOrderServiceImpl implements PurchaseOrderService {
	private static final Logger logger =
	        LoggerFactory.getLogger(PurchaseOrderServiceImpl.class);
    private final PurchaseOrderRepository purchaseOrderRepository;
    private final PurchaseOrderItemRepository purchaseOrderItemRepository;
    private final GoodsReceiptRepository goodsReceiptRepository;

    private final InventoryClient inventoryClient;
    public PurchaseOrderServiceImpl(

            PurchaseOrderRepository purchaseOrderRepository,

            PurchaseOrderItemRepository purchaseOrderItemRepository,

            GoodsReceiptRepository goodsReceiptRepository,

            InventoryClient inventoryClient) {

        this.purchaseOrderRepository = purchaseOrderRepository;

        this.purchaseOrderItemRepository = purchaseOrderItemRepository;

        this.goodsReceiptRepository = goodsReceiptRepository;

        this.inventoryClient = inventoryClient;
    }
    
    @Override
    public PurchaseOrderResponse createPurchaseOrder(
            PurchaseOrderRequest request) {

        PurchaseOrder purchaseOrder = new PurchaseOrder();

        purchaseOrder.setSupplierName(request.getSupplierName());
        purchaseOrder.setStatus(PurchaseOrderStatus.CREATED);

        purchaseOrder = purchaseOrderRepository.save(purchaseOrder);
        logger.info(
                "Purchase Order {} created for supplier {}",
                purchaseOrder.getPurchaseOrderId(),
                purchaseOrder.getSupplierName());
        return mapToResponse(purchaseOrder);
    }

    @Override
    public List<PurchaseOrderResponse> getAllPurchaseOrders() {

        return purchaseOrderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PurchaseOrderResponse getPurchaseOrderById(
            Long purchaseOrderId) {

        PurchaseOrder purchaseOrder =
                purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Purchase Order not found"));

        return mapToResponse(purchaseOrder);
    }

    @Override
    public void cancelPurchaseOrder(Long purchaseOrderId) {

        PurchaseOrder purchaseOrder =
                purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Purchase Order not found"));

        purchaseOrder.setStatus(PurchaseOrderStatus.CANCELLED);

        purchaseOrderRepository.save(purchaseOrder);
    }
    
    @Override
    public PurchaseOrderItemResponse addItem(
            Long purchaseOrderId,
            PurchaseOrderItemRequest request) {

        PurchaseOrder purchaseOrder =
                purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Purchase Order not found"));

        PurchaseOrderItem item = new PurchaseOrderItem();

        item.setPurchaseOrder(purchaseOrder);
        item.setSkuId(request.getSkuId());
        item.setWarehouseId(request.getWarehouseId());
        item.setOrderedQuantity(request.getOrderedQuantity());
        item.setReceivedQuantity(0);

        item = purchaseOrderItemRepository.save(item);
        logger.info(
                "Added SKU {} with quantity {} to Purchase Order {}",
                item.getSkuId(),
                item.getOrderedQuantity(),
                purchaseOrderId);
        
        PurchaseOrderItemResponse response =
                new PurchaseOrderItemResponse();

        response.setPurchaseOrderItemId(item.getPurchaseOrderItemId());
        response.setSkuId(item.getSkuId());
        response.setWarehouseId(item.getWarehouseId());
        response.setOrderedQuantity(item.getOrderedQuantity());
        response.setReceivedQuantity(item.getReceivedQuantity());

        return response;
    }
    @Override
    public List<PurchaseOrderItemResponse> getItems(Long purchaseOrderId) {

        PurchaseOrder purchaseOrder = purchaseOrderRepository.findById(purchaseOrderId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Purchase Order not found"));

        List<PurchaseOrderItem> items =
                purchaseOrderItemRepository.findByPurchaseOrder(purchaseOrder);

        return items.stream()
                .map(item -> {

                    PurchaseOrderItemResponse response =
                            new PurchaseOrderItemResponse();

                    response.setPurchaseOrderItemId(
                            item.getPurchaseOrderItemId());

                    response.setSkuId(
                            item.getSkuId());

                    response.setWarehouseId(
                            item.getWarehouseId());

                    response.setOrderedQuantity(
                            item.getOrderedQuantity());

                    response.setReceivedQuantity(
                            item.getReceivedQuantity());

                    return response;

                }).toList();
    }
    @Override
    public void receiveGoods(
            Long purchaseOrderItemId,
            ReceiveGoodsRequest request) {

        PurchaseOrderItem item =
                purchaseOrderItemRepository.findById(
                        purchaseOrderItemId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Purchase Order Item not found"));

        GoodsReceipt receipt =
                new GoodsReceipt();

        receipt.setPurchaseOrderItem(item);

        receipt.setReceivedQuantity(
                request.getQuantity());

        goodsReceiptRepository.save(receipt);
        logger.info(
                "Received {} units of SKU {}",
                request.getQuantity(),
                item.getSkuId());
        
        int totalReceived =
                item.getReceivedQuantity() + request.getQuantity();

        if (totalReceived > item.getOrderedQuantity()) {

            throw new InvalidReceiptException(
                    "Received quantity cannot exceed ordered quantity.");

        }

        item.setReceivedQuantity(totalReceived);

        purchaseOrderItemRepository.save(item);
        List<PurchaseOrderItem> items =
                purchaseOrderItemRepository.findByPurchaseOrder(
                        item.getPurchaseOrder());

        boolean allReceived = items.stream()
                .allMatch(i ->
                        i.getReceivedQuantity()
                                .equals(i.getOrderedQuantity()));

        if (allReceived) {

            PurchaseOrder purchaseOrder =
                    item.getPurchaseOrder();

            purchaseOrder.setStatus(
                    PurchaseOrderStatus.RECEIVED);

            purchaseOrderRepository.save(
                    purchaseOrder);
        }
        inventoryClient.receiveInventory(

                item.getSkuId(),

                item.getWarehouseId(),

                request.getQuantity()

        );
        logger.info(
                "Inventory Service updated for SKU {} at warehouse {}",
                item.getSkuId(),
                item.getWarehouseId());
    }
    private PurchaseOrderResponse mapToResponse(
            PurchaseOrder purchaseOrder) {

        PurchaseOrderResponse response =
                new PurchaseOrderResponse();

        response.setPurchaseOrderId(
                purchaseOrder.getPurchaseOrderId());

        response.setSupplierName(
                purchaseOrder.getSupplierName());

        response.setStatus(
                purchaseOrder.getStatus());

        response.setCreatedAt(
                purchaseOrder.getCreatedAt());

        return response;
    }
}