package com.example.myapp.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class CustomerUIController {

    @Autowired
    private CustomerRepository customerRepository;

    @GetMapping("/customers")
    public String showCustomerPage(Model model) {
        List<Customer> customers = customerRepository.findAll();
        model.addAttribute("customers", customers);
        return "customers";
    }

    @PostMapping("/saveCustomer")
    @ResponseBody
    public String saveCustomer(
            @RequestParam String name,
            @RequestParam(required = false, defaultValue = "") String type,
            @RequestParam(required = false, defaultValue = "") String refId,
            @RequestParam(required = false, defaultValue = "") String contactPerson,
            @RequestParam(required = false, defaultValue = "") String email,
            @RequestParam String phone,

            @RequestParam(required = false, defaultValue = "") String billingAddress,
            @RequestParam(required = false, defaultValue = "") String shippingAddress,
            @RequestParam(required = false, defaultValue = "") String gst,
            @RequestParam(required = false, defaultValue = "INR") String currency,

            @RequestParam(required = false, defaultValue = "Due on Receipt") String terms,
            @RequestParam(defaultValue = "0") double creditLimit,
            @RequestParam(required = false, defaultValue = "UPI") String paymentMethod,
            @RequestParam(defaultValue = "0") double openingBalance,

            @RequestParam(required = false, defaultValue = "") String notes
    ) {
        try {
            Customer customer = new Customer();

            customer.setName(name);
            customer.setType(type);
            customer.setRefId(refId);
            customer.setContactPerson(contactPerson);
            customer.setEmail(email);
            customer.setPhone(phone);

            customer.setBillingAddress(billingAddress);
            customer.setShippingAddress(shippingAddress);
            customer.setGst(gst);
            customer.setCurrency(currency);

            customer.setTerms(terms);
            customer.setCreditLimit(creditLimit);
            customer.setPaymentMethod(paymentMethod);
            customer.setOpeningBalance(openingBalance);

            customer.setNotes(notes);

            customerRepository.save(customer);

            return "✅ Customer Saved Successfully!";
        } catch (Exception e) {
            e.printStackTrace();
            return "❌ Error saving customer";
        }
    }

    @PostMapping("/deleteCustomer")
    @ResponseBody
    public String deleteCustomer(@RequestParam Long id) {
        try {
            customerRepository.deleteById(id);
            return "🗑 Customer Deleted!";
        } catch (Exception e) {
            return "❌ Error deleting customer";
        }
    }
}