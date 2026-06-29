package com.paves.rms.service;

import com.paves.rms.dto.BenchDTO;
import com.paves.rms.entity.Bench;
import com.paves.rms.entity.Bench.BenchStatus;
import com.paves.rms.entity.Resource;
import com.paves.rms.repository.BenchRepository;
import com.paves.rms.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BenchService {

    private final BenchRepository benchRepository;
    private final ResourceRepository resourceRepository;

    public List<BenchDTO> getAllBench() {
        return benchRepository.findAll().stream().map(this::toDTO).toList();
    }

    public BenchDTO getById(Long id) {
        return benchRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Bench entry not found: " + id));
    }

    public BenchDTO create(BenchDTO dto) {
        return toDTO(benchRepository.save(buildEntity(dto)));
    }

    public BenchDTO update(Long id, BenchDTO dto) {
        benchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Bench entry not found: " + id));
        Bench entity = buildEntity(dto);
        entity.setId(id);
        return toDTO(benchRepository.save(entity));
    }

    public void delete(Long id) {
        benchRepository.deleteById(id);
    }

    public List<BenchDTO> getByStatus(BenchStatus status) {
        return benchRepository.findByStatus(status).stream().map(this::toDTO).toList();
    }

    private Bench buildEntity(BenchDTO dto) {
        Resource resource = resourceRepository.findById(dto.getResourceId())
                .orElseThrow(() -> new RuntimeException("Resource not found: " + dto.getResourceId()));
        return Bench.builder()
                .resource(resource)
                .status(dto.getStatus())
                .build();
    }

    private BenchDTO toDTO(Bench b) {
        return BenchDTO.builder()
                .id(b.getId())
                .resourceId(b.getResource().getId())
                .resourceName(b.getResource().getEmployeeName())
                .designation(b.getResource().getDesignation())
                .status(b.getStatus())
                .build();
    }
}
