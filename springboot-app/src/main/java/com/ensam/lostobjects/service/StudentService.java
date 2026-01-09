package com.ensam.lostobjects.service;

import com.ensam.lostobjects.dao.entities.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    Student addStudent(Student student);
    Student updateStudent(Student student);
    void deleteStudent(Long id);
    Optional<Student> getStudentById(Long id);
    List<Student> getAllStudents();
    Optional<Student> getStudentByEmail(String email);
    boolean existsByEmail(String email);
}