package com.paves.rms.controller;

import com.paves.rms.dto.AllocationDTO;
import com.paves.rms.service.AllocationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/allocations")
@RequiredArgsConstructor
@Tag(name = "Allocations", description = "Manage resource-project allocations")
@CrossOrigin(origins = "*")
public class AllocationController {

    private final AllocationService allocationService;

    @GetMapping
    @Operation(summary = "Get all allocations")
    public List<AllocationDTO> getAll() {
        return allocationService.getAllAllocations();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get allocation by ID")
    public AllocationDTO getById(@PathVariable Long id) {
        return allocationService.getById(id);
    }

    @PostMapping
    @Operation(summary = "Create an allocation")
    public AllocationDTO create(@RequestBody AllocationDTO dto) {
        return allocationService.create(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update an allocation")
    public AllocationDTO update(@PathVariable Long id, @RequestBody AllocationDTO dto) {
        return allocationService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete an allocation")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        allocationService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/resource/{resourceId}")
    @Operation(summary = "Get allocations for a resource")
    public List<AllocationDTO> getByResource(@PathVariable Long resourceId) {
        return allocationService.getByResourceId(resourceId);
    }

    @GetMapping("/project/{projectId}")
    @Operation(summary = "Get allocations for a project")
    public List<AllocationDTO> getByProject(@PathVariable Long projectId) {
        return allocationService.getByProjectId(projectId);
    }
}
