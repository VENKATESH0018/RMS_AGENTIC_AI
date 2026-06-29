package com.paves.rms.service;

import com.paves.rms.dto.DemandDTO;
import com.paves.rms.entity.Demand;
import com.paves.rms.entity.Demand.DemandStatus;
import com.paves.rms.repository.DemandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DemandService {

    private final DemandRepository demandRepository;

    public List<DemandDTO> getAllDemands() {
        return demandRepository.findAll().stream().map(this::toDTO).toList();
    }

    public DemandDTO getById(Long id) {
        return demandRepository.findById(id).map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Demand not found: " + id));
    }

    public DemandDTO create(DemandDTO dto) {
        return toDTO(demandRepository.save(toEntity(dto)));
    }

    public DemandDTO update(Long id, DemandDTO dto) {
        Demand existing = demandRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Demand not found: " + id));
        existing.setRequiredSkill(dto.getRequiredSkill());
        existing.setRequiredExperience(dto.getRequiredExperience());
        existing.setRequiredResources(dto.getRequiredResources());
        existing.setStatus(dto.getStatus());
        return toDTO(demandRepository.save(existing));
    }

    public void delete(Long id) {
        demandRepository.deleteById(id);
    }

    public List<DemandDTO> getByStatus(DemandStatus status) {
        return demandRepository.findByStatus(status).stream().map(this::toDTO).toList();
    }

    public List<DemandDTO> searchBySkill(String skill) {
        return demandRepository.findByRequiredSkillContainingIgnoreCase(skill).stream().map(this::toDTO).toList();
    }

    private DemandDTO toDTO(Demand d) {
        return DemandDTO.builder()
                .id(d.getId())
                .requiredSkill(d.getRequiredSkill())
                .requiredExperience(d.getRequiredExperience())
                .requiredResources(d.getRequiredResources())
                .status(d.getStatus())
                .build();
    }

    private Demand toEntity(DemandDTO dto) {
        return Demand.builder()
                .id(dto.getId())
                .requiredSkill(dto.getRequiredSkill())
                .requiredExperience(dto.getRequiredExperience())
                .requiredResources(dto.getRequiredResources())
                .status(dto.getStatus())
                .build();
    }
}
