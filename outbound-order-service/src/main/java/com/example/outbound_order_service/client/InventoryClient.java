package com.example.outbound_order_service.client;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.outbound_order_service.dto.ReserveInventoryRequest;

@Component
public class InventoryClient {

    private final RestTemplate restTemplate;

    private static final String INVENTORY_SERVICE_URL =
            "http://localhost:8081/api/inventory";

    public InventoryClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void reserveInventory(
            String skuId,
            String warehouseId,
            Integer quantity,
            Long orderId) {

        ReserveInventoryRequest request =
                new ReserveInventoryRequest();

        request.setSkuId(skuId);
        request.setWarehouseId(warehouseId);
        request.setQuantity(quantity);
        request.setOrderId(orderId.toString());
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<ReserveInventoryRequest> entity =
                new HttpEntity<>(request, headers);
        
        System.out.println("Calling Inventory API:");
        System.out.println("SKU = " + skuId);
        System.out.println("Warehouse = " + warehouseId);
        System.out.println("Quantity = " + quantity);
        
        restTemplate.postForEntity(
                INVENTORY_SERVICE_URL
                        + "/" + skuId
                        + "/" + warehouseId
                        + "/reserve",
                entity,
                Object.class);
    }
    public void consumeReservationsByOrder(Long orderId) {

        restTemplate.postForEntity(
                INVENTORY_SERVICE_URL
                        + "/orders/"
                        + orderId
                        + "/consume",
                null,
                Object.class);

    }
}