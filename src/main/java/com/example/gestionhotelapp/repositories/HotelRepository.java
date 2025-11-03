package com.example.gestionhotelapp.repositories;
import com.example.gestionhotelapp.entities.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {}
