package com.paves.rms.service;

import com.paves.rms.dto.AllocationDTO;
import com.paves.rms.entity.Allocation;
import com.paves.rms.entity.Project;
import com.paves.rms.entity.Resource;
import com.paves.rms.repository.AllocationRepository;
import com.paves.rms.repository.ProjectRepository;
import com.paves.rms.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AllocationService {

    private final AllocationRepository allocationRepository;
    private final ResourceRepository resourceRepository;
    private final ProjectRepository projectRepository;

    public List<AllocationDTO> getAllAllocations() {
        return allocationRepository.findAll().stream().map(this::toDTO).toList();
    }

    public AllocationDTO getById(Long id) {
        return allocationRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Allocation not found: " + id));
    }

    public AllocationDTO create(AllocationDTO dto) {
        return toDTO(allocationRepository.save(buildEntity(dto)));
    }

    public AllocationDTO update(Long id, AllocationDTO dto) {
        allocationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Allocation not found: " + id));
        Allocation entity = buildEntity(dto);
        entity.setId(id);
        return toDTO(allocationRepository.save(entity));
    }

    public void delete(Long id) {
        allocationRepository.deleteById(id);
    }

    public List<AllocationDTO> getByResourceId(Long resourceId) {
        return allocationRepository.findByResourceId(resourceId).stream().map(this::toDTO).toList();
    }

    public List<AllocationDTO> getByProjectId(Long projectId) {
        return allocationRepository.findByProjectId(projectId).stream().map(this::toDTO).toList();
    }

    private Allocation buildEntity(AllocationDTO dto) {
        Resource resource = resourceRepository.findById(dto.getResourceId())
                .orElseThrow(() -> new RuntimeException("Resource not found: " + dto.getResourceId()));
        Project project = projectRepository.findById(dto.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found: " + dto.getProjectId()));
        return Allocation.builder()
                .resource(resource)
                .project(project)
                .allocationPercentage(dto.getAllocationPercentage())
                .build();
    }

    private AllocationDTO toDTO(Allocation a) {
        return AllocationDTO.builder()
                .id(a.getId())
                .resourceId(a.getResource().getId())
                .resourceName(a.getResource().getEmployeeName())
                .projectId(a.getProject().getId())
                .projectName(a.getProject().getProjectName())
                .allocationPercentage(a.getAllocationPercentage())
                .build();
    }
}
