package com.example.inbound_order_service.dto;

import java.time.LocalDateTime;

import com.example.inbound_order_service.enums.PurchaseOrderStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PurchaseOrderResponse {

    private Long purchaseOrderId;

    private String supplierName;

    private PurchaseOrderStatus status;

    private LocalDateTime createdAt;

}
