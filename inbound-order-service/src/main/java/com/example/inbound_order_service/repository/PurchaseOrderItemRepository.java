package com.example.inbound_order_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inbound_order_service.entity.PurchaseOrder;
import com.example.inbound_order_service.entity.PurchaseOrderItem;

@Repository
public interface PurchaseOrderItemRepository
        extends JpaRepository<PurchaseOrderItem, Long> {

    List<PurchaseOrderItem> findByPurchaseOrder(
            PurchaseOrder purchaseOrder);

}