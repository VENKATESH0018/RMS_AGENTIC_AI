package com.paves.rms.dto;

import com.paves.rms.entity.Bench.BenchStatus;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BenchDTO {
    private Long id;
    private Long resourceId;
    private String resourceName;
    private String designation;
    private BenchStatus status;
}
