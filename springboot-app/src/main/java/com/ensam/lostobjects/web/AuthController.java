package com.ensam.lostobjects.web;

import com.ensam.lostobjects.dao.entities.Student;
import com.ensam.lostobjects.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

@Controller
public class AuthController {

    @Autowired
    private StudentService studentService;

    // Redirect home to login page
    @GetMapping("/")
    public String home(Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()
                && !authentication.getPrincipal().equals("anonymousUser")) {
            return "redirect:/objects";  // ✅ Go to objects if logged in
        }
        return "redirect:/login";  // ✅ Go to login if not logged in
    }

    // Show login page (Spring Security handles POST /login automatically)
    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error,
                            @RequestParam(required = false) String logout,
                            @RequestParam(required = false) String success,
                            Authentication authentication,
                            Model model) {
        // If already logged in, redirect to objects
        if (authentication != null && authentication.isAuthenticated()
                && !authentication.getPrincipal().equals("anonymousUser")) {
            return "redirect:/objects";
        }
        if (error != null) {
            model.addAttribute("error", "Invalid email or password");
        }
        if (logout != null) {
            model.addAttribute("success", "You have been logged out successfully");
        }
        if (success != null) {
            model.addAttribute("success", "Registration successful! Please login.");
        }
        return "login";
    }

    // Show signup page
    @GetMapping("/signup")
    public String signupPage(Authentication authentication,Model model) {
        if (authentication != null && authentication.isAuthenticated()
                && !authentication.getPrincipal().equals("anonymousUser")) {
            return "redirect:/objects";  // ✅ Go to objects if logged in
        }
        model.addAttribute("student", new Student());
        return "signup";
    }

    // Handle user registration
    @PostMapping("/signup")
    public String signup(@ModelAttribute Student student, Model model) {
        if (studentService.existsByEmail(student.getEmail())) {
            model.addAttribute("error", "Email already exists");
            return "signup";
        }

        // Password will be encrypted in StudentManager
        studentService.addStudent(student);
        return "redirect:/login?success";
    }

    // NOTE: No POST /login method - Spring Security handles it automatically!
    // NOTE: No GET /logout method - Spring Security handles it automatically!
}