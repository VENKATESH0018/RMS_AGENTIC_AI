package com.paves.rms.service;

import com.paves.rms.dto.ResourceSkillDTO;
import com.paves.rms.entity.Resource;
import com.paves.rms.entity.ResourceSkill;
import com.paves.rms.entity.Skill;
import com.paves.rms.repository.ResourceRepository;
import com.paves.rms.repository.ResourceSkillRepository;
import com.paves.rms.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResourceSkillService {

    private final ResourceSkillRepository resourceSkillRepository;
    private final ResourceRepository resourceRepository;
    private final SkillRepository skillRepository;

    public List<ResourceSkillDTO> getAllResourceSkills() {
        return resourceSkillRepository.findAll().stream().map(this::toDTO).toList();
    }

    public ResourceSkillDTO getById(Long id) {
        return resourceSkillRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("ResourceSkill not found: " + id));
    }

    public ResourceSkillDTO create(ResourceSkillDTO dto) {
        ResourceSkill entity = buildEntity(dto);
        return toDTO(resourceSkillRepository.save(entity));
    }

    public ResourceSkillDTO update(Long id, ResourceSkillDTO dto) {
        resourceSkillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ResourceSkill not found: " + id));
        ResourceSkill entity = buildEntity(dto);
        entity.setId(id);
        return toDTO(resourceSkillRepository.save(entity));
    }

    public void delete(Long id) {
        resourceSkillRepository.deleteById(id);
    }

    public List<ResourceSkillDTO> getByResourceId(Long resourceId) {
        return resourceSkillRepository.findByResourceId(resourceId).stream().map(this::toDTO).toList();
    }

    public List<ResourceSkillDTO> getBySkillId(Long skillId) {
        return resourceSkillRepository.findBySkillId(skillId).stream().map(this::toDTO).toList();
    }

    public List<ResourceSkillDTO> findBySkillAndMinExperience(String skillName, Integer minYears) {
        return resourceSkillRepository
                .findBySkillSkillNameIgnoreCaseAndYearsOfExperienceGreaterThanEqual(skillName, minYears)
                .stream().map(this::toDTO).toList();
    }

    private ResourceSkill buildEntity(ResourceSkillDTO dto) {
        Resource resource = resourceRepository.findById(dto.getResourceId())
                .orElseThrow(() -> new RuntimeException("Resource not found: " + dto.getResourceId()));
        Skill skill = skillRepository.findById(dto.getSkillId())
                .orElseThrow(() -> new RuntimeException("Skill not found: " + dto.getSkillId()));
        return ResourceSkill.builder()
                .resource(resource)
                .skill(skill)
                .yearsOfExperience(dto.getYearsOfExperience())
                .build();
    }

    private ResourceSkillDTO toDTO(ResourceSkill rs) {
        return ResourceSkillDTO.builder()
                .id(rs.getId())
                .resourceId(rs.getResource().getId())
                .resourceName(rs.getResource().getEmployeeName())
                .skillId(rs.getSkill().getId())
                .skillName(rs.getSkill().getSkillName())
                .yearsOfExperience(rs.getYearsOfExperience())
                .build();
    }
}
