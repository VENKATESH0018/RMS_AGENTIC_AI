package com.paves.rms.controller;

import com.paves.rms.dto.ResourceDTO;
import com.paves.rms.entity.Resource.AvailabilityStatus;
import com.paves.rms.service.ResourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
@Tag(name = "Resources", description = "Manage employee resources")
@CrossOrigin(origins = "*")
public class ResourceController {

    private final ResourceService resourceService;

    @GetMapping
    @Operation(summary = "Get all resources")
    public List<ResourceDTO> getAll() {
        return resourceService.getAllResources();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get resource by ID")
    public ResourceDTO getById(@PathVariable Long id) {
        return resourceService.getResourceById(id);
    }

    @PostMapping
    @Operation(summary = "Create a new resource")
    public ResourceDTO create(@RequestBody ResourceDTO dto) {
        return resourceService.createResource(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a resource")
    public ResourceDTO update(@PathVariable Long id, @RequestBody ResourceDTO dto) {
        return resourceService.updateResource(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a resource")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        resourceService.deleteResource(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get resources by availability status")
    public List<ResourceDTO> getByStatus(@PathVariable AvailabilityStatus status) {
        return resourceService.getByStatus(status);
    }

    @GetMapping("/department/{department}")
    @Operation(summary = "Get resources by department")
    public List<ResourceDTO> getByDepartment(@PathVariable String department) {
        return resourceService.getByDepartment(department);
    }

    @GetMapping("/experience/{minYears}")
    @Operation(summary = "Get resources with minimum experience")
    public List<ResourceDTO> getByMinExperience(@PathVariable Integer minYears) {
        return resourceService.getByMinExperience(minYears);
    }
}
