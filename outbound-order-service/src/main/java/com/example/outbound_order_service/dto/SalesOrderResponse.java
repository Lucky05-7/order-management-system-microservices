package com.example.outbound_order_service.dto;

import java.time.LocalDateTime;

import com.example.outbound_order_service.enums.OrderStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SalesOrderResponse {

    private Long salesOrderId;

    private String customerName;

    private OrderStatus status;

    private LocalDateTime createdAt;

}