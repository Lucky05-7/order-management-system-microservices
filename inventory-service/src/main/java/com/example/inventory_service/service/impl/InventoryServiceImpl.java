package com.example.inventory_service.service.impl;

import java.util.stream.Collectors;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.inventory_service.dto.InventoryResponse;
import com.example.inventory_service.dto.ReceiveInventoryRequest;
import com.example.inventory_service.dto.ReserveInventoryRequest;
import com.example.inventory_service.entity.InventoryReservation;
import com.example.inventory_service.entity.Sku;
import com.example.inventory_service.entity.Warehouse;
import com.example.inventory_service.entity.WarehouseInventory;
import com.example.inventory_service.enums.ReservationStatus;
import com.example.inventory_service.exception.ResourceNotFoundException;
import com.example.inventory_service.mapper.InventoryMapper;
import com.example.inventory_service.repository.InventoryReservationRepository;
import com.example.inventory_service.repository.SkuRepository;
import com.example.inventory_service.repository.WarehouseInventoryRepository;
import com.example.inventory_service.repository.WarehouseRepository;
import com.example.inventory_service.service.InventoryService;

@Service
@Transactional
public class InventoryServiceImpl implements InventoryService {

    private final SkuRepository skuRepository;
    private final WarehouseRepository warehouseRepository;
    private final WarehouseInventoryRepository inventoryRepository;
    private final InventoryReservationRepository reservationRepository;

    public InventoryServiceImpl(
            SkuRepository skuRepository,
            WarehouseRepository warehouseRepository,
            WarehouseInventoryRepository inventoryRepository,
            InventoryReservationRepository reservationRepository) {

        this.skuRepository = skuRepository;
        this.warehouseRepository = warehouseRepository;
        this.inventoryRepository = inventoryRepository;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void receiveInventory(String skuId,
                                 String warehouseId,
                                 ReceiveInventoryRequest request) {

        Sku sku = skuRepository.findById(skuId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("SKU not found"));

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found"));

        WarehouseInventory inventory =
                inventoryRepository.findBySkuAndWarehouse(sku, warehouse)
                        .orElseGet(() -> {

                            WarehouseInventory newInventory =
                                    new WarehouseInventory();

                            newInventory.setSku(sku);
                            newInventory.setWarehouse(warehouse);
                            newInventory.setAvailableQuantity(0);
                            newInventory.setReservedQuantity(0);

                            return newInventory;
                        });

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity() + request.getQuantity());

        inventoryRepository.save(inventory);
    }

   
    @Override
    public void reserveInventory(String skuId,
                                 String warehouseId,
                                 ReserveInventoryRequest request) {

        Sku sku = skuRepository.findById(skuId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("SKU not found"));

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found"));

        WarehouseInventory inventory =
                inventoryRepository.findBySkuAndWarehouse(sku, warehouse)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Inventory not found"));

        if (inventory.getAvailableQuantity() < request.getQuantity()) {
            throw new IllegalArgumentException("Insufficient inventory available.");
        }

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity() - request.getQuantity());

        inventory.setReservedQuantity(
                inventory.getReservedQuantity() + request.getQuantity());

        inventoryRepository.save(inventory);

        InventoryReservation reservation = new InventoryReservation();

        reservation.setSku(sku);
        reservation.setWarehouse(warehouse);
        reservation.setOrderId(request.getOrderId());
        reservation.setQuantity(request.getQuantity());
        reservation.setStatus(ReservationStatus.RESERVED);

        reservationRepository.save(reservation);
    }

    @Override
    public void releaseReservation(Long reservationId) {

        InventoryReservation reservation = reservationRepository
                .findByReservationIdAndStatus(
                        reservationId,
                        ReservationStatus.RESERVED)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Reservation not found."));

        WarehouseInventory inventory = inventoryRepository
                .findBySkuAndWarehouse(
                        reservation.getSku(),
                        reservation.getWarehouse())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found."));

        inventory.setAvailableQuantity(
                inventory.getAvailableQuantity() + reservation.getQuantity());

        inventory.setReservedQuantity(
                inventory.getReservedQuantity() - reservation.getQuantity());

        inventoryRepository.save(inventory);

        reservation.setStatus(ReservationStatus.RELEASED);

        reservationRepository.save(reservation);
    }

    @Override
    public void consumeReservation(Long reservationId) {

        InventoryReservation reservation = reservationRepository
                .findByReservationIdAndStatus(
                        reservationId,
                        ReservationStatus.RESERVED)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Reservation not found."));

        WarehouseInventory inventory = inventoryRepository
                .findBySkuAndWarehouse(
                        reservation.getSku(),
                        reservation.getWarehouse())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found."));

        inventory.setReservedQuantity(
                inventory.getReservedQuantity() - reservation.getQuantity());

        inventoryRepository.save(inventory);

        reservation.setStatus(ReservationStatus.CONSUMED);

        reservationRepository.save(reservation);
    }
    @Override
    public void consumeReservationsByOrder(String orderId) {

        List<InventoryReservation> reservations =
                reservationRepository.findByOrderId(orderId);
        for (InventoryReservation reservation : reservations) {

            consumeReservation(
                    reservation.getReservationId());

        }
    }
    @Override
    public List<InventoryResponse> getAllInventory() {

        return inventoryRepository.findAll()
                .stream()
                .map(InventoryMapper::toResponse)
                .collect(Collectors.toList());
    }
    @Override
    public InventoryResponse getInventory(String skuId,
                                          String warehouseId) {

        Sku sku = skuRepository.findById(skuId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("SKU not found"));

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found"));

        WarehouseInventory inventory =
                inventoryRepository.findBySkuAndWarehouse(sku, warehouse)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Inventory not found"));

        return InventoryMapper.toResponse(inventory);
    }
    @Override
    public List<InventoryResponse> getInventoryBySku(String skuId) {

        Sku sku = skuRepository.findById(skuId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("SKU not found"));

        return inventoryRepository.findBySku(sku)
                .stream()
                .map(InventoryMapper::toResponse)
                .collect(Collectors.toList());
    }
    @Override
    public List<InventoryResponse> getInventoryByWarehouse(
            String warehouseId) {

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Warehouse not found"));

        return inventoryRepository.findByWarehouse(warehouse)
                .stream()
                .map(InventoryMapper::toResponse)
                .collect(Collectors.toList());
    }
}