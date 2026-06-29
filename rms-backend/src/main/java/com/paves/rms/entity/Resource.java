package com.paves.rms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resources")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Resource {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeName;
    private String designation;
    private Integer experienceYears;
    private String department;

    @Enumerated(EnumType.STRING)
    private AvailabilityStatus availabilityStatus;

    public enum AvailabilityStatus {
        AVAILABLE, ALLOCATED, BENCH, ON_LEAVE
    }
}
