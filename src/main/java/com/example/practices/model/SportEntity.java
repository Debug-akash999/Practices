package com.example.practices.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="sports")
@Data
public class SportEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(name = "player_count")
        private Integer playerCount;

        @Column(name = "player_name")
        private String playerName;

        @Column(name = "player_role")
        private String playerRole;
    }

