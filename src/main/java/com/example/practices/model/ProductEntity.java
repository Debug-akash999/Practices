package com.example.practices.model;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "product123")
@Data
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String name;
    private double price;
    private int quantity;

}
