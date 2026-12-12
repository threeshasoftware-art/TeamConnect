package com.projectplatform.projectplatform;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class RegistrationController {

    private final StudentService studentService;

    public RegistrationController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/register")
    public String registerStudent(@ModelAttribute Student student, Model model) {

        String result = studentService.registerStudent(student);

        model.addAttribute("message", result);

        return "register";
    }
}