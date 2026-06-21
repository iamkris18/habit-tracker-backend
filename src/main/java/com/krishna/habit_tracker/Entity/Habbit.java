package com.krishna.habit_tracker.Entity;

import jakarta.persistence.*;

@Entity
public class Habbit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @ManyToOne
    private UserEntry userEntry;
}
