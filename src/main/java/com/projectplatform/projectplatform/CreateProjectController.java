
package com.projectplatform.projectplatform;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CreateProjectController {

    private final ProjectService projectService;
    private final StudentRepository studentRepository;

    public CreateProjectController(
            ProjectService projectService,
            StudentRepository studentRepository) {
        this.projectService = projectService;
        this.studentRepository = studentRepository;
    }

    @GetMapping("/create-project")
    public String showCreateProject(HttpSession session) {

        if (session.getAttribute("loggedInEmail") == null) {
            return "redirect:/login";
        }

        return "create-project";
    }

    @PostMapping("/create-project")
    public String createProject(
            @ModelAttribute Project project,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        String email =
                (String) session.getAttribute("loggedInEmail");

        if (email == null) {
            return "redirect:/login";
        }

        var student = studentRepository.findByEmail(email);

        if (student.isEmpty()) {
            return "redirect:/login";
        }

        project.setCreatedBy(student.get().getStudentId());

        projectService.saveProject(project);

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Project created successfully!"
        );

        return "redirect:/projects";
    }
}
