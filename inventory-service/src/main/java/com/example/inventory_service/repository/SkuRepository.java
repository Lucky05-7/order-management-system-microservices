package com.example.inventory_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.inventory_service.entity.Sku;

@Repository
public interface SkuRepository extends JpaRepository<Sku, String> {

}