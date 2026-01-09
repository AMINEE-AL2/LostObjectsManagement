package com.ensam.lostobjects.web;

import com.ensam.lostobjects.dao.entities.LostObject;
import com.ensam.lostobjects.dao.entities.Student;
import com.ensam.lostobjects.dto.LostObjectDto;
import com.ensam.lostobjects.dto.StudentDto;
import com.ensam.lostobjects.dto.mapper.LostObjectMapper;
import com.ensam.lostobjects.dto.mapper.StudentMapper;
import com.ensam.lostobjects.service.LostObjectService;
import com.ensam.lostobjects.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Controller
public class LostObjectController {

    @Autowired
    private LostObjectService lostObjectService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentMapper studentMapper;

    @Autowired
    private LostObjectMapper lostObjectMapper;

    private final String UPLOAD_DIR = "uploads/";

    @GetMapping("/objects")
    public String listObjects(Model model,
                              Authentication authentication,
                              @RequestParam(name = "page", defaultValue = "0") int page,
                              @RequestParam(name = "size", defaultValue = "6") int size) {
        // Get current logged-in student
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);
        StudentDto studentDto = studentMapper.toDto(student);

        // Get paginated objects
        Page<LostObject> objectsPage = lostObjectService.getAllLostObjects(page, size);

        // Convert to DTOs
        List<LostObjectDto> objectDtos = objectsPage.getContent().stream()
                .map(lostObjectMapper::toDto)
                .collect(Collectors.toList());

        // Add attributes to model
        model.addAttribute("objects", objectDtos);
        model.addAttribute("student", studentDto);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", objectsPage.getTotalPages());
        model.addAttribute("totalItems", objectsPage.getTotalElements());

        // Create array of page numbers for navigation
        int[] pages = new int[objectsPage.getTotalPages()];
        model.addAttribute("pages", pages);

        return "objects-list";
    }

    @GetMapping("/declare")
    public String declarePage(Model model, Authentication authentication) {
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);
        StudentDto studentDto = studentMapper.toDto(student);

        model.addAttribute("lostObject", new LostObject());
        model.addAttribute("student", studentDto);
        return "declare-object";
    }

    @PostMapping("/declare")
    public String declareObject(@ModelAttribute LostObject lostObject,
                                @RequestParam("image") MultipartFile image,
                                Authentication authentication,
                                RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);

        try {
            if (!image.isEmpty()) {
                String fileName = UUID.randomUUID().toString() + "_" + image.getOriginalFilename();
                Path path = Paths.get(UPLOAD_DIR + fileName);
                Files.createDirectories(path.getParent());
                Files.write(path, image.getBytes());
                lostObject.setImagePath("/uploads/" + fileName);
            }

            lostObject.setFoundBy(student);
            lostObjectService.addLostObject(lostObject);
            redirectAttributes.addFlashAttribute("success", "Object declared successfully!");
            return "redirect:/objects";
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "Error uploading image");
            return "redirect:/declare";
        }
    }

    @PostMapping("/delete/{id}")
    public String deleteObject(@PathVariable Long id,
                               Authentication authentication,
                               RedirectAttributes redirectAttributes) {
        Student student = studentService.getStudentByEmail(authentication.getName()).orElse(null);
        LostObject object = lostObjectService.getLostObjectById(id).orElse(null);

        if (object == null) {
            redirectAttributes.addFlashAttribute("error", "Object not found!");
            return "redirect:/objects";
        }

        // Check permission: owner can delete their own, admin can delete any
        boolean isOwner = object.getFoundBy().getEmail().equals(student.getEmail());
        boolean isAdmin = student.getRole() == Student.Role.ADMIN;

        if (isOwner || isAdmin) {
            lostObjectService.deleteLostObject(id);
            redirectAttributes.addFlashAttribute("success", "Object deleted successfully!");
        } else {
            redirectAttributes.addFlashAttribute("error", "You don't have permission to delete this object!");
        }

        return "redirect:/objects";
    }
}