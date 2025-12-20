package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.service.NewsletterService;

@RestController
@CrossOrigin("*")
public class NewsletterController {

    @Autowired
    private NewsletterService newsletterService;

    @PostMapping("/addnewsletter")
    public ResponseEntity<?> addNewsletter(@RequestParam String email) {
        return newsletterService.addNewsletter(email);
    }

    @GetMapping("/getallnewsletter")
    public ResponseEntity<?> getAllNewsletter() {
        return newsletterService.getAllNewsletter();
    }
}
