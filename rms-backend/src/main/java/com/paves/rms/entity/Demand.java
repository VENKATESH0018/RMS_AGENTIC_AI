package com.paves.rms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "demands")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Demand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requiredSkill;
    private Integer requiredExperience;
    private Integer requiredResources;

    @Enumerated(EnumType.STRING)
    private DemandStatus status;

    public enum DemandStatus {
        OPEN, IN_PROGRESS, FULFILLED, CANCELLED
    }
}
