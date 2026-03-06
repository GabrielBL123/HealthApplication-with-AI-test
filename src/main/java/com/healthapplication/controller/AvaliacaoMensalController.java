package com.healthapplication.controller;

import com.healthapplication.dto.AvaliacaoMensalRequestDTO;
import com.healthapplication.dto.AvaliacaoMensalResponseDTO;
import com.healthapplication.service.AvaliacaoMensalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/avaliacoes")
@RequiredArgsConstructor
public class AvaliacaoMensalController {

    private final AvaliacaoMensalService avaliacaoMensalService;

    @GetMapping
    public ResponseEntity<List<AvaliacaoMensalResponseDTO>> findAll() {
        return ResponseEntity.ok(avaliacaoMensalService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AvaliacaoMensalResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(avaliacaoMensalService.findById(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<AvaliacaoMensalResponseDTO>> findByUsuario(@PathVariable UUID usuarioId) {
        return ResponseEntity.ok(avaliacaoMensalService.findByUsuario(usuarioId));
    }

    @PostMapping
    public ResponseEntity<AvaliacaoMensalResponseDTO> create(@Valid @RequestBody AvaliacaoMensalRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(avaliacaoMensalService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AvaliacaoMensalResponseDTO> update(@PathVariable UUID id, @Valid @RequestBody AvaliacaoMensalRequestDTO dto) {
        return ResponseEntity.ok(avaliacaoMensalService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        avaliacaoMensalService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
