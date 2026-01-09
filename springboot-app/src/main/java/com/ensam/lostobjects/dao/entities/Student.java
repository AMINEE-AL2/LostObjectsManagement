package com.ensam.lostobjects.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;

    @Column(unique = true)
    private String email;

    private String phoneNumber;

    @Enumerated(EnumType.STRING)
    private AcademicYear academicYear;  // Changed from 'major'

    @Enumerated(EnumType.STRING)
    private Major major;  // Specialization (nullable for API students)

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role = Role.STUDENT;

    @OneToMany(mappedBy = "foundBy", cascade = CascadeType.ALL)
    private List<LostObject> lostObjects = new ArrayList<>();

    public enum AcademicYear {
        API1, API2, CI1, CI2, CI3
    }

    public enum Major {
        IAGI,   // Ingénierie et Architecture des Grands Infrastructures
        GSI,    // Génie des Systèmes Industriels
        MSEI,   // Management des Systèmes d'Information et d'Énergie
        GSMI,   // Génie des Systèmes Mécaniques et Industriels
        GMAA,   // Génie Mécanique et Aéronautique Avancé
        GEM,    // Génie Électrique et Mécanique
        CSC     // Cybersécurité et Cloud
    }

    public enum Role {
        STUDENT, ADMIN
    }
}