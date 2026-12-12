package com.projectplatform.projectplatform;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class JoinProjectController {

    private final TeamMemberService teamMemberService;

    public JoinProjectController(TeamMemberService teamMemberService) {
        this.teamMemberService = teamMemberService;
    }

    @PostMapping("/join-project")
    public String joinProject(
            @RequestParam int projectId,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        String email = (String) session.getAttribute("loggedInEmail");

        if (email == null) {
            return "redirect:/login";
        }

        String result = teamMemberService.joinProject(projectId, email);

        redirectAttributes.addFlashAttribute("message", result);

        return "redirect:/projects";
    }
}
