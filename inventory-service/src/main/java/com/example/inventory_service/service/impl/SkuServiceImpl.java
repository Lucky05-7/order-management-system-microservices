package com.example.inventory_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.inventory_service.dto.SkuRequest;
import com.example.inventory_service.dto.SkuResponse;
import com.example.inventory_service.entity.Sku;
import com.example.inventory_service.exception.DuplicateResourceException;
import com.example.inventory_service.exception.ResourceNotFoundException;
import com.example.inventory_service.repository.SkuRepository;
import com.example.inventory_service.service.SkuService;

@Service
public class SkuServiceImpl implements SkuService {

    private final SkuRepository skuRepository;

    public SkuServiceImpl(SkuRepository skuRepository) {
        this.skuRepository = skuRepository;
    }

    @Override
    public SkuResponse createSku(SkuRequest request) {

        if (skuRepository.existsById(request.getSkuId())) {
            throw new DuplicateResourceException("SKU already exists.");
        }

        Sku sku = new Sku();

        sku.setSkuId(request.getSkuId());
        sku.setProductName(request.getProductName());
        sku.setProductCategory(request.getProductCategory());
        sku.setUnitPrice(request.getUnitPrice());

        sku = skuRepository.save(sku);

        return mapToResponse(sku);
    }

    @Override
    public List<SkuResponse> getAllSkus() {

        return skuRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SkuResponse getSkuById(String skuId) {

        Sku sku = skuRepository.findById(skuId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("SKU not found with ID : " + skuId));

        return mapToResponse(sku);
    }

    @Override
    public SkuResponse updateSku(String skuId, SkuRequest request) {

        Sku sku = skuRepository.findById(skuId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("SKU not found with ID : " + skuId));

        sku.setProductName(request.getProductName());
        sku.setProductCategory(request.getProductCategory());
        sku.setUnitPrice(request.getUnitPrice());

        sku = skuRepository.save(sku);

        return mapToResponse(sku);
    }

    @Override
    public void deleteSku(String skuId) {

        if (!skuRepository.existsById(skuId)) {
            throw new ResourceNotFoundException("SKU not found with ID : " + skuId);
        }

        skuRepository.deleteById(skuId);
    }

    private SkuResponse mapToResponse(Sku sku) {

        SkuResponse response = new SkuResponse();

        response.setSkuId(sku.getSkuId());
        response.setProductName(sku.getProductName());
        response.setProductCategory(sku.getProductCategory());
        response.setUnitPrice(sku.getUnitPrice());
        response.setCreatedAt(sku.getCreatedAt());

        return response;
    }

}