package com.healthapplication.dto;

import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class RespostaResponseDTO {
    private UUID id;
    private UUID avaliacaoId;
    private UUID perguntaId;
    private String perguntaTexto;
    private Integer valor;
    private LocalDateTime createdAt;
}
