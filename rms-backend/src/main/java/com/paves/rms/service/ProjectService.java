package com.paves.rms.service;

import com.paves.rms.dto.ProjectDTO;
import com.paves.rms.entity.Project;
import com.paves.rms.entity.Project.ProjectStatus;
import com.paves.rms.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public List<ProjectDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(this::toDTO).toList();
    }

    public ProjectDTO getProjectById(Long id) {
        return projectRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Project not found: " + id));
    }

    public ProjectDTO createProject(ProjectDTO dto) {
        return toDTO(projectRepository.save(toEntity(dto)));
    }

    public ProjectDTO updateProject(Long id, ProjectDTO dto) {
        Project existing = projectRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found: " + id));
        existing.setProjectName(dto.getProjectName());
        existing.setClientName(dto.getClientName());
        existing.setStatus(dto.getStatus());
        return toDTO(projectRepository.save(existing));
    }

    public void deleteProject(Long id) {
        projectRepository.deleteById(id);
    }

    public List<ProjectDTO> getByStatus(ProjectStatus status) {
        return projectRepository.findByStatus(status).stream().map(this::toDTO).toList();
    }

    private ProjectDTO toDTO(Project p) {
        return ProjectDTO.builder()
                .id(p.getId())
                .projectName(p.getProjectName())
                .clientName(p.getClientName())
                .status(p.getStatus())
                .build();
    }

    private Project toEntity(ProjectDTO dto) {
        return Project.builder()
                .id(dto.getId())
                .projectName(dto.getProjectName())
                .clientName(dto.getClientName())
                .status(dto.getStatus())
                .build();
    }
}
