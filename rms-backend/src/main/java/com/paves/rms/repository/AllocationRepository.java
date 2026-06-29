package com.paves.rms.repository;

import com.paves.rms.entity.Allocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AllocationRepository extends JpaRepository<Allocation, Long> {
    List<Allocation> findByResourceId(Long resourceId);
    List<Allocation> findByProjectId(Long projectId);
}
