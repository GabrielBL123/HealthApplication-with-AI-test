package com.healthapplication.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class RespostaRequestDTO {
    @NotNull
    private UUID avaliacaoId;
    @NotNull
    private UUID perguntaId;
    @NotNull
    @Min(1)
    @Max(5)
    private Integer valor;
}
