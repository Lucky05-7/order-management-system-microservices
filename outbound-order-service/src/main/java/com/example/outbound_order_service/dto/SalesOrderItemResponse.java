package com.example.outbound_order_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SalesOrderItemResponse {

    private Long salesOrderItemId;

    private String skuId;

    private String warehouseId;

    private Integer orderedQuantity;

}