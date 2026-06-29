package com.paves.rms.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResourceSkillDTO {
    private Long id;
    private Long resourceId;
    private String resourceName;
    private Long skillId;
    private String skillName;
    private Integer yearsOfExperience;
}
