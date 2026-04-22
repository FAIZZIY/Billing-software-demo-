package com.example.myapp.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin
public class CustomerController {

    @Autowired
    private CustomerService service;

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer) {
        return service.saveCustomer(customer);
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @GetMapping("/phone/{phone}")
    public Customer getByPhone(@PathVariable String phone) {
        return service.getByPhone(phone);
    }

    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        service.deleteCustomer(id);
        return "Customer deleted successfully";
    }
    @GetMapping("/search")
    @ResponseBody
    public List<Customer> searchCustomers(@RequestParam String keyword) {
        return customerRepository.findByNameContainingIgnoreCase(keyword);
    }
}