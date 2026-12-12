package com.projectplatform.projectplatform;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TeamMemberRepository
        extends JpaRepository<TeamMember, Integer> {

    boolean existsByProjectIdAndStudentId(int projectId, int studentId);

    long countByProjectId(int projectId);

    List<TeamMember> findAllByStudentId(int studentId);

    List<TeamMember> findAllByProjectId(int projectId);
}