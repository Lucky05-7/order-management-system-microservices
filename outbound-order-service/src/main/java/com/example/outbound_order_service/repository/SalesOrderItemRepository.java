package com.example.outbound_order_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.outbound_order_service.entity.SalesOrder;
import com.example.outbound_order_service.entity.SalesOrderItem;

@Repository
public interface SalesOrderItemRepository
        extends JpaRepository<SalesOrderItem, Long> {

    List<SalesOrderItem> findBySalesOrder(
            SalesOrder salesOrder);

}