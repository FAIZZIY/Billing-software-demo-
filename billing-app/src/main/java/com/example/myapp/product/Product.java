package com.example.myapp.product;

import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(name = "selling_price")
    private double sellingPrice;

    @Column(name = "purchase_price")
    private double purchasePrice;

    @Column(name = "stock_qty")
    private int stockQty;

    private String category;

    @Column(name = "item_code")
    private String itemCode;

    @Column(name = "unique_code")
    private String uniqueCode;

    @Column(name = "low_stock")
    private int lowStock;

    private double tax;
    private String unit;
    private String description;

    public Product() {}

    // GETTERS
    public Long getId() { return id; }
    public String getName() { return name; }
    public double getSellingPrice() { return sellingPrice; }
    public double getPurchasePrice() { return purchasePrice; }
    public int getStockQty() { return stockQty; }
    public String getCategory() { return category; }
    public String getItemCode() { return itemCode; }
    public String getUniqueCode() { return uniqueCode; }
    public int getLowStock() { return lowStock; }
    public double getTax() { return tax; }
    public String getUnit() { return unit; }
    public String getDescription() { return description; }

    // SETTERS
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setSellingPrice(double sellingPrice) { this.sellingPrice = sellingPrice; }
    public void setPurchasePrice(double purchasePrice) { this.purchasePrice = purchasePrice; }
    public void setStockQty(int stockQty) { this.stockQty = stockQty; }
    public void setCategory(String category) { this.category = category; }
    public void setItemCode(String itemCode) { this.itemCode = itemCode; }
    public void setUniqueCode(String uniqueCode) { this.uniqueCode = uniqueCode; }
    public void setLowStock(int lowStock) { this.lowStock = lowStock; }
    public void setTax(double tax) { this.tax = tax; }
    public void setUnit(String unit) { this.unit = unit; }
    public void setDescription(String description) { this.description = description; }
}