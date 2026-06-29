package com.paves.rms.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resource_skills")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResourceSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_id")
    private Resource resource;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "skill_id")
    private Skill skill;

    private Integer yearsOfExperience;
}
