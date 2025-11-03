package com.example.gestionhotelapp.services;

import com.example.gestionhotelapp.entities.Client;
import com.example.gestionhotelapp.repositories.ClientRepository;
import org.springframework.stereotype.Service; // ✅ singulier, pas Services
import java.util.List;

@Service
public class ClientService {
    private final ClientRepository repo;

    public ClientService(ClientRepository repo) {
        this.repo = repo;
    }

    public List<Client> getAll() {
        return repo.findAll();
    }

    public Client getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Client save(Client c) {
        return repo.save(c);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
