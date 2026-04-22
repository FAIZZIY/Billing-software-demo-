package com.example.myapp.customer;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    // 🔍 Search by phone
    Customer findByPhone(String phone);

    // 🔍 Search by name (FOR AUTOCOMPLETE 🔥)
    List<Customer> findByNameContainingIgnoreCase(String keyword);
}