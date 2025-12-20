package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.service.ContactService;

@RestController
@CrossOrigin("*")
public class ContactController {

    @Autowired
    private ContactService contactService;

    @PostMapping("/addcontact")
    public ResponseEntity<?> addContact(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String mobile,
            @RequestParam String city) {

        return contactService.addContact(fullName, email, mobile, city);
    }

    @GetMapping("/getallcontacts")
    public ResponseEntity<?> getAllContacts() {
        return contactService.getAllContacts();
    }
}
