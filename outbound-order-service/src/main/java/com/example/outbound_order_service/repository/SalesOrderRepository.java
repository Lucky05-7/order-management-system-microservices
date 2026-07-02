package com.example.outbound_order_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.outbound_order_service.entity.SalesOrder;

@Repository
public interface SalesOrderRepository
        extends JpaRepository<SalesOrder, Long> {

}