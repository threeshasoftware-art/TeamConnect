package com.projectplatform.projectplatform;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Integer> {

    List<Project> findAllByProjectIdIn(List<Integer> projectIds);

}