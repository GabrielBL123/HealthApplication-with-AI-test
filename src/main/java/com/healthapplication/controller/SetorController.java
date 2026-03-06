package com.healthapplication.controller;

import com.healthapplication.dto.SetorRequestDTO;
import com.healthapplication.dto.SetorResponseDTO;
import com.healthapplication.service.SetorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/setores")
@RequiredArgsConstructor
public class SetorController {

    private final SetorService setorService;

    @GetMapping
    public ResponseEntity<List<SetorResponseDTO>> findAll() {
        return ResponseEntity.ok(setorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(setorService.findById(id));
    }

    @GetMapping("/empresa/{empresaId}")
    public ResponseEntity<List<SetorResponseDTO>> findByEmpresa(@PathVariable UUID empresaId) {
        return ResponseEntity.ok(setorService.findByEmpresa(empresaId));
    }

    @PostMapping
    public ResponseEntity<SetorResponseDTO> create(@Valid @RequestBody SetorRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(setorService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SetorResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody SetorRequestDTO dto) {
        return ResponseEntity.ok(setorService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        setorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
