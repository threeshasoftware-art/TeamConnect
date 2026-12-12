
package com.projectplatform.projectplatform;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProjectDetailsController {

    private final ProjectService projectService;

    public ProjectDetailsController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping("/project-details/{id}")
    public String projectDetails(
            @PathVariable int id,
            Model model) {

        var project = projectService.getProjectById(id);

        if (project.isEmpty()) {
            return "redirect:/projects";
        }

        model.addAttribute("project", project.get());

        return "project-details";
    }
}
