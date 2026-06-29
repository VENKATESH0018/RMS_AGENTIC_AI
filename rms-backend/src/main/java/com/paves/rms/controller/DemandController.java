package com.paves.rms.controller;

import com.paves.rms.dto.DemandDTO;
import com.paves.rms.entity.Demand.DemandStatus;
import com.paves.rms.service.DemandService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/demands")
@RequiredArgsConstructor
@Tag(name = "Demands", description = "Manage resource demands")
@CrossOrigin(origins = "*")
public class DemandController {

    private final DemandService demandService;

    @GetMapping
    @Operation(summary = "Get all demands")
    public List<DemandDTO> getAll() {
        return demandService.getAllDemands();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get demand by ID")
    public DemandDTO getById(@PathVariable Long id) {
        return demandService.getById(id);
    }

    @PostMapping
    @Operation(summary = "Create a demand")
    public DemandDTO create(@RequestBody DemandDTO dto) {
        return demandService.create(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a demand")
    public DemandDTO update(@PathVariable Long id, @RequestBody DemandDTO dto) {
        return demandService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a demand")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        demandService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get demands by status")
    public List<DemandDTO> getByStatus(@PathVariable DemandStatus status) {
        return demandService.getByStatus(status);
    }

    @GetMapping("/search")
    @Operation(summary = "Search demands by required skill")
    public List<DemandDTO> search(@RequestParam String skill) {
        return demandService.searchBySkill(skill);
    }
}
