package com.paves.rms.dto;

import com.paves.rms.entity.Resource.AvailabilityStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResourceDTO {
    private Long id;
    private String employeeName;
    private String designation;
    private Integer experienceYears;
    private String department;
    private AvailabilityStatus availabilityStatus;
}
