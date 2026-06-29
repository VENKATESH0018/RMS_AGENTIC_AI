package com.paves.rms.repository;

import com.paves.rms.entity.ResourceSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceSkillRepository extends JpaRepository<ResourceSkill, Long> {
    List<ResourceSkill> findByResourceId(Long resourceId);
    List<ResourceSkill> findBySkillId(Long skillId);
    List<ResourceSkill> findBySkillSkillNameIgnoreCaseAndYearsOfExperienceGreaterThanEqual(String skillName, Integer years);
}
