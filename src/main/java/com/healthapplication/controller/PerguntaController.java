package com.healthapplication.controller;

import com.healthapplication.dto.PerguntaRequestDTO;
import com.healthapplication.dto.PerguntaResponseDTO;
import com.healthapplication.service.PerguntaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/perguntas")
@RequiredArgsConstructor
public class PerguntaController {

    private final PerguntaService perguntaService;

    @GetMapping
    public ResponseEntity<List<PerguntaResponseDTO>> findAll() {
        return ResponseEntity.ok(perguntaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PerguntaResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(perguntaService.findById(id));
    }

    @GetMapping("/fator/{fatorId}")
    public ResponseEntity<List<PerguntaResponseDTO>> findByFator(@PathVariable UUID fatorId) {
        return ResponseEntity.ok(perguntaService.findByFator(fatorId));
    }

    @PostMapping
    public ResponseEntity<PerguntaResponseDTO> create(@Valid @RequestBody PerguntaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(perguntaService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PerguntaResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody PerguntaRequestDTO dto) {
        return ResponseEntity.ok(perguntaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        perguntaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
