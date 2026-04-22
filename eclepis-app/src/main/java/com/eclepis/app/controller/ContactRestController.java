package com.eclepis.app.controller;

import com.eclepis.app.model.Contact;
import com.eclepis.app.service.ContactService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contacts")
public class ContactRestController {
    private final ContactService service;

    public ContactRestController(ContactService service) { this.service = service; }

    @GetMapping
    public List<Contact> all() { return service.findAll(); }

    @PostMapping
    public Contact create(@RequestBody Contact c) { return service.save(c); }
}
