package com.paves.rms.dto;

import com.paves.rms.entity.Demand.DemandStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DemandDTO {
    private Long id;
    private String requiredSkill;
    private Integer requiredExperience;
    private Integer requiredResources;
    private DemandStatus status;
}
