package com.paves.rms.service;

import com.paves.rms.dto.SkillDTO;
import com.paves.rms.entity.Skill;
import com.paves.rms.repository.SkillRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SkillService {

    private final SkillRepository skillRepository;

    public List<SkillDTO> getAllSkills() {
        return skillRepository.findAll().stream().map(this::toDTO).toList();
    }

    public SkillDTO getSkillById(Long id) {
        return skillRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Skill not found: " + id));
    }

    public SkillDTO createSkill(SkillDTO dto) {
        return toDTO(skillRepository.save(toEntity(dto)));
    }

    public SkillDTO updateSkill(Long id, SkillDTO dto) {
        Skill existing = skillRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Skill not found: " + id));
        existing.setSkillName(dto.getSkillName());
        existing.setProficiencyLevel(dto.getProficiencyLevel());
        return toDTO(skillRepository.save(existing));
    }

    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }

    public List<SkillDTO> searchSkills(String name) {
        return skillRepository.findBySkillNameContainingIgnoreCase(name).stream().map(this::toDTO).toList();
    }

    private SkillDTO toDTO(Skill s) {
        return SkillDTO.builder()
                .id(s.getId())
                .skillName(s.getSkillName())
                .proficiencyLevel(s.getProficiencyLevel())
                .build();
    }

    private Skill toEntity(SkillDTO dto) {
        return Skill.builder()
                .id(dto.getId())
                .skillName(dto.getSkillName())
                .proficiencyLevel(dto.getProficiencyLevel())
                .build();
    }
}
