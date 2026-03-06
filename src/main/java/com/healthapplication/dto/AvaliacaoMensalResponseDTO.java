package com.healthapplication.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class AvaliacaoMensalResponseDTO {
    private UUID id;
    private UUID usuarioId;
    private String usuarioLogin;
    private UUID empresaId;
    private String empresaNome;
    private UUID setorId;
    private String setorNome;
    private String competencia;
    private LocalDateTime createdAt;
    private LocalDateTime submittedAt;
    private Boolean isActive;
}
