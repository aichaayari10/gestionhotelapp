package com.example.gestionhotelapp.controllers;

import com.example.gestionhotelapp.entities.Room;
import com.example.gestionhotelapp.services.RoomService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/rooms")
@CrossOrigin(origins = "*")
public class RoomController {

    private final RoomService service; // ✅ cohérent partout (singulier)

    public RoomController(RoomService service) {
        this.service = service; // ✅ nom corrigé
    }

    @GetMapping
    public List<Room> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Room getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping
    public Room save(@RequestBody Room room) {
        return service.save(room); // ✅ correction de la faute "servicse"
    }

    @PutMapping("/{id}")
    public Room update(@PathVariable Long id, @RequestBody Room r) {
        r.setId(id);
        return service.save(r);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

