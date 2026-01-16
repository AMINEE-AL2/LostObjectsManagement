package com.ensam.lostobjects.dao.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LostObject {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private String location;

    private LocalDate foundDate;

    @Enumerated(EnumType.STRING)
    private ObjectType type;

    private String imagePath;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student foundBy;

    public enum ObjectType {
        ELECTRONICS,           // Phones, laptops, chargers
        CLOTHING,             // Jackets, hoodies
        SCHOOL_SUPPLIES,      // Books, pens, notebooks, pencils
        PERSONAL_ITEMS,       // Keys, wallet, umbrella, water bottle
        OTHER                 // Everything else
    }
}