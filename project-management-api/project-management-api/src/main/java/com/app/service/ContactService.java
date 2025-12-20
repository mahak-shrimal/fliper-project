package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.app.entity.Contact;
import com.app.repository.ContactRepository;

@Service
public class ContactService {

    @Autowired
    private ContactRepository contactRepository;

    public ResponseEntity<?> addContact(
            String fullName,
            String email,
            String mobile,
            String city) {

        Contact c = new Contact();
        c.setFullName(fullName);
        c.setEmail(email);
        c.setMobile(mobile);
        c.setCity(city);

        Contact saved = contactRepository.save(c);

        if (saved != null) {
            return ResponseEntity.status(HttpStatus.OK).body(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Contact save nahi hua");
        }
    }

    public ResponseEntity<?> getAllContacts() {

        List<Contact> list = contactRepository.findAll();

        if (!list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body(list);
        } else {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("Koi contact nahi mila");
        }
    }
}
