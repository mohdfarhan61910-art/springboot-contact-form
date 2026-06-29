package com.example.demo;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class FormController {

    @Autowired
    private ContactRepository repository;

    @PostMapping("/api/submit")
    public String handleFormSubmit(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("message") String message) {

        Contact contact = new Contact(name, email, message);
        repository.save(contact);

        return "<h3>Thank you, " + name + "! Your data has been saved successfully.</h3>";
    }

    @GetMapping("/contacts")
    public List<Contact> getAllContacts() {
        return repository.findAll();
    }
}