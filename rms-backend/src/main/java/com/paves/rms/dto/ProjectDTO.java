package com.paves.rms.dto;

import com.paves.rms.entity.Project.ProjectStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectDTO {
    private Long id;
    private String projectName;
    private String clientName;
    private ProjectStatus status;
}
