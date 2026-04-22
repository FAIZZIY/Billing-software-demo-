package com.example.myapp.billing;

import com.example.myapp.customer.Customer;
import com.example.myapp.customer.CustomerRepository;
import com.example.myapp.product.Product;
import com.example.myapp.product.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class BillingUIController {

    @Autowired
    private BillingService billingService;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    // OPEN HTML PAGE
    @GetMapping("/createInvoice")
    public String showPage() {
        return "create-invoice";
    }

    // HANDLE FORM SUBMISSION
    @PostMapping("/saveInvoice")
    @ResponseBody
    public String saveInvoice(@RequestParam Long customerId,
                             @RequestParam Long productId,
                             @RequestParam int quantity) {

        // 🔍 Fetch Customer
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            return "❌ Customer not found!";
        }

        // 🔍 Fetch Product
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) {
            return "❌ Product not found!";
        }

        // 🧾 Create Invoice Item
        InvoiceItem item = new InvoiceItem();
        item.setProduct(product);
        item.setQuantity(quantity);

        // 📄 Create Invoice
        Invoice invoice = new Invoice();
        invoice.setCustomer(customer);
        invoice.setItems(Arrays.asList(item));

        // 🔥 CALL YOUR LOGIC
        Invoice savedInvoice = billingService.createInvoice(invoice);

        return "✅ Invoice Created! Total = " + savedInvoice.getTotalAmount();
    }
}