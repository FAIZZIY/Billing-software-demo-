package com.example.myapp.report;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ReportUIController {

    @GetMapping("/reports")
    public String showReportsPage() {
        return "reports";
    }
}