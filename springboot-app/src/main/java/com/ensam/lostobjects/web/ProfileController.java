package com.ensam.lostobjects.web;

import com.ensam.lostobjects.dao.entities.Student;
import com.ensam.lostobjects.dto.StudentDto;
import com.ensam.lostobjects.dto.mapper.StudentMapper;
import com.ensam.lostobjects.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private StudentMapper studentMapper;

    @GetMapping
    public String viewProfile(Authentication authentication, Model model) {
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);
        StudentDto studentDto = studentMapper.toDto(student);  // Convert to DTO

        model.addAttribute("student", studentDto);  // Using DTO (no password exposed)
        return "profile";
    }

    @GetMapping("/edit")
    public String editProfile(Authentication authentication, Model model) {
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);
        StudentDto studentDto = studentMapper.toDto(student);

        model.addAttribute("student", studentDto);  // Using DTO
        return "edit-profile";
    }

    @PostMapping("/update")
    public String updateProfile(@RequestParam String fullName,
                                @RequestParam String phoneNumber,
                                @RequestParam String email,
                                @RequestParam(required = false) String academicYear,
                                @RequestParam(required = false) String major,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);

        if (student == null) {
            return "redirect:/login";
        }

        // Check if email is changed and already exists
        if (!student.getEmail().equals(email) && studentService.existsByEmail(email)) {
            redirectAttributes.addFlashAttribute("error", "Email already exists");
            return "redirect:/profile/edit";
        }

        student.setFullName(fullName);
        student.setPhoneNumber(phoneNumber);
        student.setEmail(email);

        if (academicYear != null && !academicYear.isEmpty()) {
            student.setAcademicYear(Student.AcademicYear.valueOf(academicYear));
        }

        // Only set major if provided (CI students)
        if (major != null && !major.isEmpty()) {
            student.setMajor(Student.Major.valueOf(major));
        } else {
            student.setMajor(null);  // Clear major for API students
        }

        studentService.updateStudent(student);
        redirectAttributes.addFlashAttribute("success", "Profile updated successfully!");
        return "redirect:/profile";
    }

    @GetMapping("/change-password")
    public String changePasswordPage(Authentication authentication, Model model) {
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);
        StudentDto studentDto = studentMapper.toDto(student);

        model.addAttribute("student", studentDto);  // Using DTO
        return "change-password";
    }

    @PostMapping("/change-password")
    public String changePassword(@RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Authentication authentication,
                                 RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);

        if (student == null) {
            return "redirect:/login";
        }

        // Verify current password
        if (!passwordEncoder.matches(currentPassword, student.getPassword())) {
            redirectAttributes.addFlashAttribute("error", "Current password is incorrect");
            return "redirect:/profile/change-password";
        }

        // Verify new password confirmation
        if (!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error", "New passwords do not match");
            return "redirect:/profile/change-password";
        }

        // Update password
        student.setPassword(passwordEncoder.encode(newPassword));
        studentService.updateStudent(student);

        redirectAttributes.addFlashAttribute("success", "Password changed successfully!");
        return "redirect:/profile";
    }
}