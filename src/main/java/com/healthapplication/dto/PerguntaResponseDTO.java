package com.healthapplication.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class PerguntaResponseDTO {
    private UUID id;
    private UUID fatorId;
    private String fatorNome;
    private String texto;
    private Integer ordem;
    private Boolean ativa;
}
