package com.healthapplication.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class SetorResponseDTO {
    private UUID id;
    private String nome;
    private UUID empresaId;
    private String empresaNome;
}
