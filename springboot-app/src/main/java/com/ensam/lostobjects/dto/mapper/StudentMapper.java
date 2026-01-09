package com.ensam.lostobjects.dto.mapper;

import com.ensam.lostobjects.dao.entities.Student;
import com.ensam.lostobjects.dto.StudentDto;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {

    public StudentDto toDto(Student student) {
        if (student == null) {
            return null;
        }

        StudentDto dto = new StudentDto();
        BeanUtils.copyProperties(student, dto, "password", "academicYear", "major");

        // Convert enums to strings
        dto.setAcademicYear(student.getAcademicYear() != null ? student.getAcademicYear().name() : null);
        dto.setMajor(student.getMajor() != null ? student.getMajor().name() : null);
        dto.setRole(student.getRole() != null ? student.getRole().name() : null);

        return dto;
    }

    public Student toEntity(StudentDto dto) {
        if (dto == null) {
            return null;
        }

        Student student = new Student();
        BeanUtils.copyProperties(dto, student, "academicYear", "major", "role");

        // Convert strings to enums
        if (dto.getAcademicYear() != null) {
            student.setAcademicYear(Student.AcademicYear.valueOf(dto.getAcademicYear()));
        }
        if (dto.getMajor() != null && !dto.getMajor().isEmpty()) {
            student.setMajor(Student.Major.valueOf(dto.getMajor()));
        }
        if (dto.getRole() != null) {
            student.setRole(Student.Role.valueOf(dto.getRole()));
        }

        return student;
    }

    public void updateEntityFromDto(StudentDto dto, Student student) {
        if (dto == null || student == null) {
            return;
        }

        BeanUtils.copyProperties(dto, student, "id", "password", "academicYear", "major", "role");

        // Convert strings to enums
        if (dto.getAcademicYear() != null) {
            student.setAcademicYear(Student.AcademicYear.valueOf(dto.getAcademicYear()));
        }
        if (dto.getMajor() != null && !dto.getMajor().isEmpty()) {
            student.setMajor(Student.Major.valueOf(dto.getMajor()));
        }
        if (dto.getRole() != null) {
            student.setRole(Student.Role.valueOf(dto.getRole()));
        }
    }
}