package com.healthapplication.controller;

import com.healthapplication.dto.SetorAverageDTO;
import com.healthapplication.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    @GetMapping("/setor/{setorId}")
    public ResponseEntity<SetorAverageDTO> getSetorAverage(
            @PathVariable UUID setorId,
            @RequestParam String competencia) {
        return ResponseEntity.ok(analyticsService.getSetorAverage(setorId, competencia));
    }
}
