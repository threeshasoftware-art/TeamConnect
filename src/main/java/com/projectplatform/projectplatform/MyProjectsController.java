
package com.projectplatform.projectplatform;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class MyProjectsController {

    private final TeamMemberService teamMemberService;

    public MyProjectsController(TeamMemberService teamMemberService) {
        this.teamMemberService = teamMemberService;
    }

    @GetMapping("/my-projects")
    public String myProjects(HttpSession session, Model model) {

        String email = (String) session.getAttribute("loggedInEmail");

        if (email == null) {
            return "redirect:/login";
        }

        List<Project> projects =
                teamMemberService.getMyProjects(email);

        Map<Integer, List<Student>> teamMembersMap =
                new HashMap<>();

        for (Project project : projects) {
            teamMembersMap.put(
                    project.getProjectId(),
                    teamMemberService.getTeamMembers(
                            project.getProjectId()
                    )
            );
        }

        model.addAttribute("projects", projects);
        model.addAttribute("teamMembersMap", teamMembersMap);

        return "my-projects";
    }
}
