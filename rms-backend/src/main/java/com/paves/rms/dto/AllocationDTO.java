package com.paves.rms.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AllocationDTO {
    private Long id;
    private Long resourceId;
    private String resourceName;
    private Long projectId;
    private String projectName;
    private Integer allocationPercentage;
}
