package com.example.myapp.inventory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@CrossOrigin
public class InventoryController {

    @Autowired
    private InventoryService service;

    // ADD / UPDATE STOCK
    @PostMapping
    public Inventory addStock(@RequestBody Inventory inventory) {
        return service.saveInventory(inventory);
    }

    // VIEW STOCK
    @GetMapping
    public List<Inventory> getAll() {
        return service.getAll();
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted successfully";
    }
}