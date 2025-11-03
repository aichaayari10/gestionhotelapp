package com.example.gestionhotelapp.services;

import com.example.gestionhotelapp.entities.Room;
import com.example.gestionhotelapp.repositories.RoomRepository;
import org.springframework.stereotype.Service; // ✅ attention : Service, pas Services
import java.util.List;

@Service
public class RoomService {
    private final RoomRepository repo;

    public RoomService(RoomRepository repo) {
        this.repo = repo;
    }

    public List<Room> getAll() {
        return repo.findAll();
    }

    public Room getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Room save(Room r) {
        return repo.save(r);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
