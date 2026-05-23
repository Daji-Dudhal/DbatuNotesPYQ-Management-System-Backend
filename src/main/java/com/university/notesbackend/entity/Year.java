package com.university.notesbackend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "years")
@Data
public class Year {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String yearName;
}