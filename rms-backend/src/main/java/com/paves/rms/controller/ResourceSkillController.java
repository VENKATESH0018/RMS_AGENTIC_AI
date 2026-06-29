package com.paves.rms.controller;

import com.paves.rms.dto.ResourceSkillDTO;
import com.paves.rms.service.ResourceSkillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resource-skills")
@RequiredArgsConstructor
@Tag(name = "Resource Skills", description = "Manage skills assigned to resources")
@CrossOrigin(origins = "*")
public class ResourceSkillController {

    private final ResourceSkillService resourceSkillService;

    @GetMapping
    @Operation(summary = "Get all resource-skill mappings")
    public List<ResourceSkillDTO> getAll() {
        return resourceSkillService.getAllResourceSkills();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get resource-skill by ID")
    public ResourceSkillDTO getById(@PathVariable Long id) {
        return resourceSkillService.getById(id);
    }

    @PostMapping
    @Operation(summary = "Assign a skill to a resource")
    public ResourceSkillDTO create(@RequestBody ResourceSkillDTO dto) {
        return resourceSkillService.create(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a resource-skill mapping")
    public ResourceSkillDTO update(@PathVariable Long id, @RequestBody ResourceSkillDTO dto) {
        return resourceSkillService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove a skill from a resource")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        resourceSkillService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/resource/{resourceId}")
    @Operation(summary = "Get all skills for a resource")
    public List<ResourceSkillDTO> getByResource(@PathVariable Long resourceId) {
        return resourceSkillService.getByResourceId(resourceId);
    }

    @GetMapping("/skill/{skillId}")
    @Operation(summary = "Get all resources with a specific skill")
    public List<ResourceSkillDTO> getBySkill(@PathVariable Long skillId) {
        return resourceSkillService.getBySkillId(skillId);
    }

    @GetMapping("/search")
    @Operation(summary = "Find resources by skill name and minimum experience")
    public List<ResourceSkillDTO> search(@RequestParam String skillName,
                                         @RequestParam(defaultValue = "0") Integer minYears) {
        return resourceSkillService.findBySkillAndMinExperience(skillName, minYears);
    }
}
