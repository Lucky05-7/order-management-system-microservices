package com.example.inventory_service.service;

import java.util.List;

import com.example.inventory_service.dto.SkuRequest;
import com.example.inventory_service.dto.SkuResponse;

public interface SkuService {

    SkuResponse createSku(SkuRequest request);

    List<SkuResponse> getAllSkus();

    SkuResponse getSkuById(String skuId);

    SkuResponse updateSku(String skuId, SkuRequest request);

    void deleteSku(String skuId);

}
