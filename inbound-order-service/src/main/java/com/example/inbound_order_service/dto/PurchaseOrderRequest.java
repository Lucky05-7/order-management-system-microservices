package com.example.inbound_order_service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PurchaseOrderRequest {

    @NotBlank(message = "Supplier name is required")
    private String supplierName;

}