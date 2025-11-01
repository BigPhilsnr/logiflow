package com.logiflow.controller;

import com.logiflow.model.OrderStatus;
import com.logiflow.model.SalesOrder;
import com.logiflow.repository.SalesOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/sales-orders")
@PreAuthorize("hasRole('ADMIN') or hasRole('MANAGER')")
public class SalesOrderController {

    @Autowired
    private SalesOrderRepository salesOrderRepository;

    @GetMapping
    public List<SalesOrder> getAllSalesOrders() {
        return salesOrderRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SalesOrder> getSalesOrderById(@PathVariable Long id) {
        return salesOrderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public SalesOrder createSalesOrder(@Valid @RequestBody SalesOrder salesOrder) {
        return salesOrderRepository.save(salesOrder);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SalesOrder> updateSalesOrder(@PathVariable Long id, @Valid @RequestBody SalesOrder orderDetails) {
        return salesOrderRepository.findById(id)
                .map(order -> {
                    order.setOrderDate(orderDetails.getOrderDate());
                    order.setExpectedDeliveryDate(orderDetails.getExpectedDeliveryDate());
                    order.setStatus(orderDetails.getStatus());
                    order.setTotalAmount(orderDetails.getTotalAmount());
                    order.setCustomer(orderDetails.getCustomer());
                    order.setOrderItems(orderDetails.getOrderItems());
                    return ResponseEntity.ok(salesOrderRepository.save(order));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalesOrder(@PathVariable Long id) {
        if (salesOrderRepository.existsById(id)) {
            salesOrderRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/customer/{customerId}")
    public List<SalesOrder> getSalesOrdersByCustomer(@PathVariable Long customerId) {
        return salesOrderRepository.findByCustomerId(customerId);
    }

    @GetMapping("/status/{status}")
    public List<SalesOrder> getSalesOrdersByStatus(@PathVariable OrderStatus status) {
        return salesOrderRepository.findByStatus(status);
    }
}