package com.example.purchase.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Purchase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemName;
    private int quantity;
    private double price;
    private LocalDate date = LocalDate.now();

    // Getters and setters
}
