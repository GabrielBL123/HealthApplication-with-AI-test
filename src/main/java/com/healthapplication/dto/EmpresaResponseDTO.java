package com.healthapplication.dto;

import lombok.Data;
import java.util.UUID;

@Data
public class EmpresaResponseDTO {
    private UUID id;
    private String cnpj;
    private String nome;
    private String email;
    private String telefone;
}
