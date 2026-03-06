package com.healthapplication.dto;

import com.healthapplication.model.UsuarioFuncao;
import lombok.Data;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class UsuarioResponseDTO {
    private UUID id;
    private String login;
    private UsuarioFuncao role;
    private String cargo;
    private UUID setorId;
    private String setorNome;
    private UUID empresaId;
    private String empresaNome;
    private LocalDateTime tempoDeTrabalho;
    private Duration jornada;
}
