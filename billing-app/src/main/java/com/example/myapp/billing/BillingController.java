package com.example.myapp.billing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/billing")
@CrossOrigin
public class BillingController {

    @Autowired
    private BillingService service;

    // API for Postman / future mobile app
    @PostMapping
    public Invoice createBill(@RequestBody Invoice invoice) {
        return service.createInvoice(invoice);
    }
}