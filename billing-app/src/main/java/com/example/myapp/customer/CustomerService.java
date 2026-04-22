package com.example.myapp.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repository;

    // ADD CUSTOMER
    public Customer saveCustomer(Customer customer) {
        return repository.save(customer);
    }

    // GET ALL CUSTOMERS
    public List<Customer> getAllCustomers() {
        return repository.findAll();
    }

    // SEARCH BY PHONE
    public Customer getByPhone(String phone) {
        return repository.findByPhone(phone);
    }

    // DELETE CUSTOMER
    public void deleteCustomer(Long id) {
        repository.deleteById(id);
    }
}