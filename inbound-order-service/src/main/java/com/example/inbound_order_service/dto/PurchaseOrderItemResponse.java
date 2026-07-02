package com.example.inbound_order_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PurchaseOrderItemResponse {

    private Long purchaseOrderItemId;

    private String skuId;

    private String warehouseId;

    private Integer orderedQuantity;

    private Integer receivedQuantity;
}