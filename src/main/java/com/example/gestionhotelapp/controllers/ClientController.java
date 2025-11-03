package com.example.gestionhotelapp.controllers;

import com.example.gestionhotelapp.entities.Client;
import com.example.gestionhotelapp.services.ClientService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "*")
public class ClientController {

    private final ClientService service; // ✅ renommé pour cohérence

    public ClientController(ClientService service) {
        this.service = service;
    }

    // 🔹 Obtenir la liste de tous les clients
    @GetMapping
    public List<Client> getAll() {
        return service.getAll();
    }

    // 🔹 Obtenir un client par son ID
    @GetMapping("/{id}")
    public Client getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // 🔹 Ajouter un nouveau client
    @PostMapping
    public Client save(@RequestBody Client client) {
        return service.save(client);
    }

    // 🔹 Modifier un client existant
    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @RequestBody Client c) {
        Client existing = service.getById(id);
        if (existing != null) {
            c.setId(existing.getId());
            return service.save(c);
        } else {
            return null;
        }
    }

    // 🔹 Supprimer un client
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
