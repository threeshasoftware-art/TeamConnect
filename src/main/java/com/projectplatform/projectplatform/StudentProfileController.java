
package com.projectplatform.projectplatform;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StudentProfileController {

    private final StudentRepository studentRepository;

    public StudentProfileController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping("/profile")
    public String profile(HttpSession session, Model model) {

        String email = (String) session.getAttribute("loggedInEmail");

        if (email == null) {
            return "redirect:/login";
        }

        var student = studentRepository.findByEmail(email);

        if (student.isEmpty()) {
            return "redirect:/login";
        }

        model.addAttribute("student", student.get());

        return "profile";
    }
}
