package com.healthapplication.controller;

import com.healthapplication.dto.RespostaRequestDTO;
import com.healthapplication.dto.RespostaResponseDTO;
import com.healthapplication.service.RespostaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/respostas")
@RequiredArgsConstructor
public class RespostaController {

    private final RespostaService respostaService;

    @GetMapping
    public ResponseEntity<List<RespostaResponseDTO>> findAll() {
        return ResponseEntity.ok(respostaService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RespostaResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(respostaService.findById(id));
    }

    @GetMapping("/avaliacao/{avaliacaoId}")
    public ResponseEntity<List<RespostaResponseDTO>> findByAvaliacao(@PathVariable UUID avaliacaoId) {
        return ResponseEntity.ok(respostaService.findByAvaliacao(avaliacaoId));
    }

    @PostMapping
    public ResponseEntity<RespostaResponseDTO> create(@Valid @RequestBody RespostaRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(respostaService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RespostaResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody RespostaRequestDTO dto) {
        return ResponseEntity.ok(respostaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        respostaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
