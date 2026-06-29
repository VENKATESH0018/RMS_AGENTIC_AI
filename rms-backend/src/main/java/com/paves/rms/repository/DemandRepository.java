package com.paves.rms.repository;

import com.paves.rms.entity.Demand;
import com.paves.rms.entity.Demand.DemandStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DemandRepository extends JpaRepository<Demand, Long> {
    List<Demand> findByStatus(DemandStatus status);
    List<Demand> findByRequiredSkillContainingIgnoreCase(String skill);
}
