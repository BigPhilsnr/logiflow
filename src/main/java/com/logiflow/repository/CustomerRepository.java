package com.logiflow.repository;

import com.logiflow.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    List<Customer> findByCustomerType(String customerType);
    List<Customer> findByNameContainingIgnoreCase(String name);
}