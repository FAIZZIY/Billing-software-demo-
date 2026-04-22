package com.eclepis.app.controller;

import com.eclepis.app.model.Contact;
import com.eclepis.app.service.ContactService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class HomeController {

    private final ContactService contactService;

    public HomeController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping
    public String index() {
        return "index"; // src/main/resources/templates/index.html
    }

    @GetMapping("about")
    public String about() { return "about"; }

    @GetMapping("contact")
    public String contactForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "contact";
    }

    @PostMapping("contact")
    public String submitContact(@ModelAttribute Contact contact, Model model) {
        contactService.save(contact);
        model.addAttribute("success", "Thanks — we got your message!");
        return "contact";
    }
}
