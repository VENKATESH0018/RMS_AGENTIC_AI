package com.paves.rms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "bench")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Bench {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_id")
    private Resource resource;

    @Enumerated(EnumType.STRING)
    private BenchStatus status;

    public enum BenchStatus {
        READY, TRAINING, SHADOW, LOW_UTILIZATION
    }
}
