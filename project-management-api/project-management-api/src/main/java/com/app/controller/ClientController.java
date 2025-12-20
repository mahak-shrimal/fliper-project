package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.app.service.ClientService;

@RestController
@CrossOrigin("*")
public class ClientController {

    @Autowired
    private ClientService clientService;

    @PostMapping("/addclient")
    public ResponseEntity<?> addClient(
            @RequestParam String name,
            @RequestParam String description,
            @RequestParam String designation,
            @RequestParam String imageUrl) {

        return clientService.addClient(name, description, designation, imageUrl);
    }

    @GetMapping("/getallclients")
    public ResponseEntity<?> getAllClients() {
        return clientService.getAllClients();
    }
}
