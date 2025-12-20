package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.app.entity.Newsletter;
import com.app.repository.NewsletterRepository;

@Service
public class NewsletterService {

    @Autowired
    private NewsletterRepository newsletterRepository;

    public ResponseEntity<?> addNewsletter(String email) {

        Newsletter n = new Newsletter();
        n.setEmail(email);

        Newsletter saved = newsletterRepository.save(n);

        if (saved != null) {
            return ResponseEntity.status(HttpStatus.OK).body(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Email subscribe nahi hua");
        }
    }

    public ResponseEntity<?> getAllNewsletter() {

        List<Newsletter> list = newsletterRepository.findAll();

        if (!list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body(list);
        } else {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("Koi subscribed email nahi mila");
        }
    }
}
