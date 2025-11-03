package com.example.gestionhotelapp.entities;

import jakarta.persistence.*; // ✅ indispensable pour les annotations JPA
import lombok.Getter;
import lombok.Setter;

@Entity // ✅ et non @Entities
@Getter
@Setter
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roomNumber;
    private String type;
    private double price;

    @ManyToOne
    @JoinColumn(name = "hotel_id")
    private Hotel hotel; // ✅ relation correcte avec Hotel
}

