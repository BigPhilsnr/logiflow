package com.logiflow.repository;

import com.logiflow.model.SalesOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalesOrderRepository extends JpaRepository<SalesOrder, Long> {
    List<SalesOrder> findByCustomerId(Long customerId);
    List<SalesOrder> findByStatus(com.logiflow.model.OrderStatus status);
}