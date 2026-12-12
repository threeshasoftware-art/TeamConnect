package com.projectplatform.projectplatform;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "team_members")
public class TeamMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "project_id", nullable = false)
    private int projectId;

    @Column(name = "student_id", nullable = false)
    private int studentId;

    @Column(name = "joined_at")
    private LocalDateTime joinedAt;

    @PrePersist
    public void onJoin() {
        joinedAt = LocalDateTime.now();
    }

    public int getId() {
        return id;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }
}