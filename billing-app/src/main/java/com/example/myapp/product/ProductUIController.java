package com.example.myapp.product;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductUIController {

    @GetMapping("/products")
    public String showProductPage() {
        return "products";   // opens products.html
    }
}