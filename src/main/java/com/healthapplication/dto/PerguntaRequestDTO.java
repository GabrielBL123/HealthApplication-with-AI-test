package com.healthapplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class PerguntaRequestDTO {
    @NotNull
    private UUID fatorId;
    @NotBlank
    private String texto;
    private Integer ordem;
    private Boolean ativa = true;
}
