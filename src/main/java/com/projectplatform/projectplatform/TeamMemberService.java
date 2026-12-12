
package com.projectplatform.projectplatform;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeamMemberService {

    private final TeamMemberRepository teamMemberRepository;
    private final ProjectRepository projectRepository;
    private final StudentRepository studentRepository;

    public TeamMemberService(
            TeamMemberRepository teamMemberRepository,
            ProjectRepository projectRepository,
            StudentRepository studentRepository) {

        this.teamMemberRepository = teamMemberRepository;
        this.projectRepository = projectRepository;
        this.studentRepository = studentRepository;
    }

    public String joinProject(int projectId, String email) {

        var project = projectRepository.findById(projectId);

        if (project.isEmpty()) {
            return "Project not found!";
        }

        var student = studentRepository.findByEmail(email);

        if (student.isEmpty()) {
            return "Student not found!";
        }

        int studentId = student.get().getStudentId();

        if (teamMemberRepository
                .existsByProjectIdAndStudentId(projectId, studentId)) {
            return "You have already joined this project!";
        }

        long currentMembers =
                teamMemberRepository.countByProjectId(projectId);

        Integer requiredMembers =
                project.get().getRequiredMembers();

        if (requiredMembers != null &&
                currentMembers >= requiredMembers) {
            return "Sorry! This project team is full.";
        }

        TeamMember member = new TeamMember();
        member.setProjectId(projectId);
        member.setStudentId(studentId);

        teamMemberRepository.save(member);

        return "Successfully joined the project!";
    }

    public List<Project> getMyProjects(String email) {

        var student = studentRepository.findByEmail(email);

        if (student.isEmpty()) {
            return List.of();
        }

        int studentId = student.get().getStudentId();

        List<TeamMember> memberships =
                teamMemberRepository.findAllByStudentId(studentId);

        List<Integer> projectIds = memberships.stream()
                .map(TeamMember::getProjectId)
                .distinct()
                .collect(Collectors.toList());

        return projectRepository.findAllByProjectIdIn(projectIds);
    }

    public List<Student> getTeamMembers(int projectId) {

        List<TeamMember> memberships =
                teamMemberRepository.findAllByProjectId(projectId);

        return memberships.stream()
                .map(member ->
                        studentRepository.findById(member.getStudentId())
                                .orElse(null))
                .filter(student -> student != null)
                .collect(Collectors.toList());
    }
}
