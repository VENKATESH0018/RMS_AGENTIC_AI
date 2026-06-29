package com.paves.rms.dto;

import com.paves.rms.entity.Skill.ProficiencyLevel;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SkillDTO {
    private Long id;
    private String skillName;
    private ProficiencyLevel proficiencyLevel;
}
