package com.example.inbound_order_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.example.inbound_order_service.dto.ReceiveGoodsRequest;

@Component
public class InventoryClient {

    private final RestTemplate restTemplate;

    public InventoryClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public void receiveInventory(String skuId,
                                 String warehouseId,
                                 Integer quantity) {

        ReceiveGoodsRequest request =
                new ReceiveGoodsRequest();

        request.setQuantity(quantity);

        restTemplate.put(

            "http://localhost:8081/api/inventory/"
                    + skuId + "/"
                    + warehouseId
                    + "/receive",

            request

        );
    }

}