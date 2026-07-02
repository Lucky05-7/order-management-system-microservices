package com.example.inventory_service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WarehouseResponse {

    private String warehouseId;
    private String warehouseName;
    private String city;
    private String country;
}