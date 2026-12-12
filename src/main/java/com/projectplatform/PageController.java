package com.projectplatform.projectplatform;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    private final ProjectService projectService;

    public PageController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/projects")
    public String projects(HttpSession session, Model model) {

        if (session.getAttribute("loggedInEmail") == null) {
            return "redirect:/login";
        }

        model.addAttribute("projects", projectService.getAllProjects());

        return "projects";
    }
}