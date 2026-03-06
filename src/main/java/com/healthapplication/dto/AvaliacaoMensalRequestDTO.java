package com.healthapplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class AvaliacaoMensalRequestDTO {
    @NotNull
    private UUID usuarioId;
    @NotBlank
    private String competencia;
}
