package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.app.entity.Client;
import com.app.repository.ClientRepository;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public ResponseEntity<?> addClient(
            String name,
            String description,
            String designation,
            String imageUrl) {

        Client c = new Client();
        c.setName(name);
        c.setDescription(description);
        c.setDesignation(designation);
        c.setImageUrl(imageUrl);

        Client saved = clientRepository.save(c);

        if (saved != null) {
            return ResponseEntity.status(HttpStatus.OK).body(saved);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Client add nahi hua");
        }
    }

    public ResponseEntity<?> getAllClients() {

        List<Client> list = clientRepository.findAll();

        if (!list.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body(list);
        } else {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                    .body("Koi client nahi mila");
        }
    }
}
