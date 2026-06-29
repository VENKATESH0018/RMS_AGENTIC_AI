package com.paves.rms.controller;

import com.paves.rms.dto.SkillDTO;
import com.paves.rms.service.SkillService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/skills")
@RequiredArgsConstructor
@Tag(name = "Skills", description = "Manage skills catalog")
@CrossOrigin(origins = "*")
public class SkillController {

    private final SkillService skillService;

    @GetMapping
    @Operation(summary = "Get all skills")
    public List<SkillDTO> getAll() {
        return skillService.getAllSkills();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get skill by ID")
    public SkillDTO getById(@PathVariable Long id) {
        return skillService.getSkillById(id);
    }

    @PostMapping
    @Operation(summary = "Create a skill")
    public SkillDTO create(@RequestBody SkillDTO dto) {
        return skillService.createSkill(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a skill")
    public SkillDTO update(@PathVariable Long id, @RequestBody SkillDTO dto) {
        return skillService.updateSkill(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a skill")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        skillService.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    @Operation(summary = "Search skills by name")
    public List<SkillDTO> search(@RequestParam String name) {
        return skillService.searchSkills(name);
    }
}
