package com.ensam.lostobjects.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDto {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String academicYear;  // Changed from 'major'
    private String major;         // Specialization
    private String role;

    // NO PASSWORD FIELD!
}