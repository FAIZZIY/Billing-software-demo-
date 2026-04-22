package com.example.myapp.billing;
import com.example.myapp.inventory.Inventory;
import com.example.myapp.inventory.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service   // 🔥 THIS IS THE MOST IMPORTANT LINE
public class BillingService {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private InventoryRepository inventoryRepository;

    // 🔥 YOUR METHOD (KEEP AS IT IS)
    public Invoice createInvoice(Invoice invoice) {

        double total = 0;

        for (InvoiceItem item : invoice.getItems()) {

            Inventory inv = inventoryRepository.findByProductId(item.getProduct().getId());

            if (inv == null) {
                throw new RuntimeException("Product not found in inventory");
            }

            if (inv.getQuantity() < item.getQuantity()) {
                throw new RuntimeException("Not enough stock for product ID: " + item.getProduct().getId());
            }

            double price = inv.getProduct().getPrice();
            item.setPrice(price);

            double itemTotal = price * item.getQuantity();
            total += itemTotal;

            inv.setQuantity(inv.getQuantity() - item.getQuantity());
            inventoryRepository.save(inv);
        }

        invoice.setTotalAmount(total);
        invoice.setDate(new java.util.Date());

        return invoiceRepository.save(invoice);
    }
}