package com.example.inventory_service.repository;

import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventory_service.entity.InventoryReservation;
import com.example.inventory_service.enums.ReservationStatus;
import java.util.List;
@Repository
public interface InventoryReservationRepository
        extends JpaRepository<InventoryReservation, Long> {

    Optional<InventoryReservation> findByReservationIdAndStatus(
            Long reservationId,
            ReservationStatus status);
    List<InventoryReservation> findByOrderId(String orderId);
}