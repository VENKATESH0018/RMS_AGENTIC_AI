package com.paves.rms.service;

import com.paves.rms.dto.ResourceDTO;
import com.paves.rms.entity.Resource;
import com.paves.rms.entity.Resource.AvailabilityStatus;
import com.paves.rms.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public List<ResourceDTO> getAllResources() {
        return resourceRepository.findAll().stream().map(this::toDTO).toList();
    }

    public ResourceDTO getResourceById(Long id) {
        return resourceRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Resource not found: " + id));
    }

    public ResourceDTO createResource(ResourceDTO dto) {
        Resource saved = resourceRepository.save(toEntity(dto));
        return toDTO(saved);
    }

    public ResourceDTO updateResource(Long id, ResourceDTO dto) {
        Resource existing = resourceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource not found: " + id));
        existing.setEmployeeName(dto.getEmployeeName());
        existing.setDesignation(dto.getDesignation());
        existing.setExperienceYears(dto.getExperienceYears());
        existing.setDepartment(dto.getDepartment());
        existing.setAvailabilityStatus(dto.getAvailabilityStatus());
        return toDTO(resourceRepository.save(existing));
    }

    public void deleteResource(Long id) {
        resourceRepository.deleteById(id);
    }

    public List<ResourceDTO> getByStatus(AvailabilityStatus status) {
        return resourceRepository.findByAvailabilityStatus(status).stream().map(this::toDTO).toList();
    }

    public List<ResourceDTO> getByDepartment(String department) {
        return resourceRepository.findByDepartment(department).stream().map(this::toDTO).toList();
    }

    public List<ResourceDTO> getByMinExperience(Integer years) {
        return resourceRepository.findByExperienceYearsGreaterThanEqual(years).stream().map(this::toDTO).toList();
    }

    private ResourceDTO toDTO(Resource r) {
        return ResourceDTO.builder()
                .id(r.getId())
                .employeeName(r.getEmployeeName())
                .designation(r.getDesignation())
                .experienceYears(r.getExperienceYears())
                .department(r.getDepartment())
                .availabilityStatus(r.getAvailabilityStatus())
                .build();
    }

    private Resource toEntity(ResourceDTO dto) {
        return Resource.builder()
                .id(dto.getId())
                .employeeName(dto.getEmployeeName())
                .designation(dto.getDesignation())
                .experienceYears(dto.getExperienceYears())
                .department(dto.getDepartment())
                .availabilityStatus(dto.getAvailabilityStatus())
                .build();
    }
}
