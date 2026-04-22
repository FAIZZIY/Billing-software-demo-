package com.example.myapp.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.myapp.model.Invoice;
import com.example.myapp.model.InvoiceItem;
import com.example.myapp.repository.InvoiceRepository;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository repository;

    public Invoice createInvoice(Invoice invoice) {

        double total = 0;
        double gstTotal = 0;

        for (InvoiceItem item : invoice.getItems()) {
            double itemTotal = item.getPrice() * item.getQuantity();
            double itemGst = itemTotal * item.getGstPercent() / 100;

            item.setTotal(itemTotal + itemGst);
            item.setInvoice(invoice);

            total += itemTotal;
            gstTotal += itemGst;
        }

        invoice.setInvoiceDate(LocalDateTime.now());
        invoice.setTotalAmount(total);
        invoice.setGstAmount(gstTotal);
        invoice.setNetAmount(total + gstTotal);
        invoice.setInvoiceNumber("INV-" + System.currentTimeMillis());

        return repository.save(invoice);
    }
}
