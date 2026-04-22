package com.example.myapp.barcode;

import com.example.myapp.product.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class BarcodeUIController {

    @Autowired
    private BarcodeService barcodeService;

    @GetMapping("/barcode")
    public String showBarcodePage(Model model) {

        List<Product> products = barcodeService.getAllProducts();

        model.addAttribute("products", products);

        return "barcode";
    }
}