package com.paves.rms.repository;

import com.paves.rms.entity.Resource;
import com.paves.rms.entity.Resource.AvailabilityStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, Long> {
    List<Resource> findByAvailabilityStatus(AvailabilityStatus status);
    List<Resource> findByDepartment(String department);
    List<Resource> findByExperienceYearsGreaterThanEqual(Integer years);
}
