package com.example.outbound_order_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SalesOrderRequest {

    @NotBlank(message = "Customer name is required")
    private String customerName;

}