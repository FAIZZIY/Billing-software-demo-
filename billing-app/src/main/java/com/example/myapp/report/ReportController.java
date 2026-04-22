package com.example.myapp.report;

import com.example.myapp.billing.Invoice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin
public class ReportController {

    @Autowired
    private ReportService service;

    // VIEW ALL INVOICES
    @GetMapping("/invoices")
    public List<Invoice> getInvoices() {
        return service.getAllInvoices();
    }

    // TOTAL SALES
    @GetMapping("/total-sales")
    public double getTotalSales() {
        return service.getTotalSales();
    }
}