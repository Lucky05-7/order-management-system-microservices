package com.example.inventory_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventory_service.entity.Warehouse;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, String> {

}