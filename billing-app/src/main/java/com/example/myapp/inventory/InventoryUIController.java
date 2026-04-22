package com.example.myapp.inventory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class InventoryUIController {

    @Autowired
    private InventoryRepository inventoryRepository;

    // 🟢 OPEN INVENTORY PAGE
    @GetMapping("/inventory")
    public String showInventoryPage(Model model) {

        // 🔥 FETCH ALL INVENTORY DATA
        List<Inventory> inventoryList = inventoryRepository.findAll();

        // SEND TO UI
        model.addAttribute("inventoryList", inventoryList);

        return "inventory";   // opens inventory.html
    }

    // 🟢 ADD / UPDATE STOCK
    @PostMapping("/updateStock")
    @ResponseBody
    public String updateStock(@RequestParam Long productId,
                              @RequestParam int quantity) {

        Inventory inv = inventoryRepository.findByProductId(productId);

        if (inv == null) {
            return "❌ Product not found in inventory";
        }

        inv.setQuantity(inv.getQuantity() + quantity);

        inventoryRepository.save(inv);

        return "✅ Stock Updated Successfully!";
    }

    // 🟢 DELETE INVENTORY ITEM
    @PostMapping("/deleteInventory")
    @ResponseBody
    public String deleteInventory(@RequestParam Long id) {

        inventoryRepository.deleteById(id);

        return "🗑 Inventory Deleted!";
    }
}