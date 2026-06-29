package com.paves.rms.repository;

import com.paves.rms.entity.Project;
import com.paves.rms.entity.Project.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
    List<Project> findByStatus(ProjectStatus status);
    List<Project> findByClientNameContainingIgnoreCase(String clientName);
}
