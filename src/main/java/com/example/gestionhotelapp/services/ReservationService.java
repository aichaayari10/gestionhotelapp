package com.example.gestionhotelapp.services;

import com.example.gestionhotelapp.entities.Reservation;
import com.example.gestionhotelapp.repositories.ReservationRepository;
import org.springframework.stereotype.Service;  // ✅ singulier ici
import java.util.List;

@Service  // ✅ pas @Services
public class ReservationService {
    private final ReservationRepository repo;

    public ReservationService(ReservationRepository repo) {
        this.repo = repo;
    }

    public List<Reservation> getAll() {
        return repo.findAll();
    }

    public Reservation getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Reservation save(Reservation r) {
        return repo.save(r);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

