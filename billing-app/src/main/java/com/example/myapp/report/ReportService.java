package com.example.myapp.report;

import com.example.myapp.billing.Invoice;
import com.example.myapp.billing.InvoiceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    // GET ALL INVOICES
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }

    // TOTAL SALES
    public double getTotalSales() {
        return invoiceRepository.findAll()
                .stream()
                .mapToDouble(Invoice::getTotalAmount)
                .sum();
    }
}