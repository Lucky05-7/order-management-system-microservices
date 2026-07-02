package com.example.inventory_service.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.inventory_service.dto.WarehouseRequest;
import com.example.inventory_service.dto.WarehouseResponse;
import com.example.inventory_service.entity.Warehouse;
import com.example.inventory_service.exception.DuplicateResourceException;
import com.example.inventory_service.exception.ResourceNotFoundException;
import com.example.inventory_service.repository.WarehouseRepository;
import com.example.inventory_service.service.WarehouseService;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseServiceImpl(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }

    @Override
    public WarehouseResponse createWarehouse(WarehouseRequest request) {

        if (warehouseRepository.existsById(request.getWarehouseId())) {
            throw new DuplicateResourceException("Warehouse already exists.");
        }

        Warehouse warehouse = new Warehouse();

        warehouse.setWarehouseId(request.getWarehouseId());
        warehouse.setWarehouseName(request.getWarehouseName());
        warehouse.setCity(request.getCity());
        warehouse.setCountry(request.getCountry());

        warehouse = warehouseRepository.save(warehouse);

        return mapToResponse(warehouse);
    }

    @Override
    public List<WarehouseResponse> getAllWarehouses() {
        return warehouseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public WarehouseResponse getWarehouseById(String warehouseId) {

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found with ID : " + warehouseId));

        return mapToResponse(warehouse);
    }

    @Override
    public WarehouseResponse updateWarehouse(String warehouseId, WarehouseRequest request) {

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found with ID : " + warehouseId));

        warehouse.setWarehouseName(request.getWarehouseName());
        warehouse.setCity(request.getCity());
        warehouse.setCountry(request.getCountry());

        warehouse = warehouseRepository.save(warehouse);

        return mapToResponse(warehouse);
    }

    @Override
    public void deleteWarehouse(String warehouseId) {

        if (!warehouseRepository.existsById(warehouseId)) {
            throw new ResourceNotFoundException("Warehouse not found with ID : " + warehouseId);
        }

        warehouseRepository.deleteById(warehouseId);
    }

    private WarehouseResponse mapToResponse(Warehouse warehouse) {

        WarehouseResponse response = new WarehouseResponse();

        response.setWarehouseId(warehouse.getWarehouseId());
        response.setWarehouseName(warehouse.getWarehouseName());
        response.setCity(warehouse.getCity());
        response.setCountry(warehouse.getCountry());

        return response;
    }
}