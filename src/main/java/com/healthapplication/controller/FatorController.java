package com.healthapplication.controller;

import com.healthapplication.dto.FatorRequestDTO;
import com.healthapplication.dto.FatorResponseDTO;
import com.healthapplication.service.FatorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/fatores")
@RequiredArgsConstructor
public class FatorController {

    private final FatorService fatorService;

    @GetMapping
    public ResponseEntity<List<FatorResponseDTO>> findAll() {
        return ResponseEntity.ok(fatorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FatorResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(fatorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<FatorResponseDTO> create(@Valid @RequestBody FatorRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fatorService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FatorResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody FatorRequestDTO dto) {
        return ResponseEntity.ok(fatorService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        fatorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
