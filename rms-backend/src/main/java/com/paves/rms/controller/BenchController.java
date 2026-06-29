package com.paves.rms.controller;

import com.paves.rms.dto.BenchDTO;
import com.paves.rms.entity.Bench.BenchStatus;
import com.paves.rms.service.BenchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bench")
@RequiredArgsConstructor
@Tag(name = "Bench", description = "Manage bench resources")
@CrossOrigin(origins = "*")
public class BenchController {

    private final BenchService benchService;

    @GetMapping
    @Operation(summary = "Get all bench entries")
    public List<BenchDTO> getAll() {
        return benchService.getAllBench();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get bench entry by ID")
    public BenchDTO getById(@PathVariable Long id) {
        return benchService.getById(id);
    }

    @PostMapping
    @Operation(summary = "Add a resource to bench")
    public BenchDTO create(@RequestBody BenchDTO dto) {
        return benchService.create(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update bench entry")
    public BenchDTO update(@PathVariable Long id, @RequestBody BenchDTO dto) {
        return benchService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove a resource from bench")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        benchService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get bench resources by status")
    public List<BenchDTO> getByStatus(@PathVariable BenchStatus status) {
        return benchService.getByStatus(status);
    }
}
