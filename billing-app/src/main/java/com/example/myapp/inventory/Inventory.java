package com.example.myapp.inventory;

import com.example.myapp.product.Product;
import jakarta.persistence.*;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link with product
    @OneToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private int quantity;

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {   // IMPORTANT
        this.id = id;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}