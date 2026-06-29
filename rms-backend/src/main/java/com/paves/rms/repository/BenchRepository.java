package com.paves.rms.repository;

import com.paves.rms.entity.Bench;
import com.paves.rms.entity.Bench.BenchStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BenchRepository extends JpaRepository<Bench, Long> {
    List<Bench> findByStatus(BenchStatus status);
    List<Bench> findByResourceId(Long resourceId);
}
