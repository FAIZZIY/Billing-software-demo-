package com.example.myapp.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductService service;

    // ✅ ADD PRODUCT
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return service.saveProduct(product);
    }

    // ✅ GET ALL PRODUCTS
    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    // ✅ GET ONE PRODUCT
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    // 🔥 UPDATE PRODUCT (EDIT)
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product product) {

        Product existing = service.getProductById(id);

        existing.setName(product.getName());
        existing.setSellingPrice(product.getSellingPrice());
        existing.setStockQty(product.getStockQty());

        return service.saveProduct(existing);
    }

    // 🔥 DELETE PRODUCT
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }

    // 🔥🔥 NEW: REDUCE STOCK (FOR BILLING)
    @PostMapping("/sell")
    public void sellProduct(@RequestParam Long id, @RequestParam int qty) {
        service.reduceStock(id, qty);
    }
}