package com.healthapplication.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

@Data
public class SetorRequestDTO {
    @NotBlank
    private String nome;
    @NotNull
    private UUID empresaId;
}
