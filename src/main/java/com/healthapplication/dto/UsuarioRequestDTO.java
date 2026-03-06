package com.healthapplication.dto;

import com.healthapplication.model.UsuarioFuncao;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class UsuarioRequestDTO {
    @NotBlank
    private String login;
    @NotBlank
    private String passwordHash;
    private UsuarioFuncao role;
    private String cargo;
    private UUID setorId;
    private UUID empresaId;
    private LocalDateTime tempoDeTrabalho;
    private Duration jornada;
}
