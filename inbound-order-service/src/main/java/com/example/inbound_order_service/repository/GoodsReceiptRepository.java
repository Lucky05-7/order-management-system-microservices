package com.example.inbound_order_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inbound_order_service.entity.GoodsReceipt;
import com.example.inbound_order_service.entity.PurchaseOrderItem;

@Repository
public interface GoodsReceiptRepository
        extends JpaRepository<GoodsReceipt, Long> {

    List<GoodsReceipt> findByPurchaseOrderItem(
            PurchaseOrderItem purchaseOrderItem);

}