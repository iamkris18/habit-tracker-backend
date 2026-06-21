package com.krishna.habit_tracker.Entity;

import com.krishna.habit_tracker.Enums.Status;
import jakarta.persistence.*;
import jdk.jshell.Snippet;

import java.time.LocalDate;

@Entity
public class HabbitEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne
    private Habbit habbit;

    private LocalDate date;
    @Enumerated(EnumType.STRING)
    private Status status;

}
