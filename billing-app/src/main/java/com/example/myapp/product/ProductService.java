package com.example.myapp.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repo;

    // SAVE / UPDATE
    public Product saveProduct(Product product) {
        return repo.save(product);
    }

    // GET ALL
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // GET ONE
    public Product getProductById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    // DELETE
    public void deleteProduct(Long id) {
        repo.deleteById(id);
    }
    public void reduceStock(Long id, int qty) {

        Product product = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        if (product.getStockQty() < qty) {
            throw new RuntimeException("Not enough stock");
        }

        product.setStockQty(product.getStockQty() - qty);

        repo.save(product);
    }
}