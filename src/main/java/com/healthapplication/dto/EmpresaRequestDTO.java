package com.healthapplication.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmpresaRequestDTO {
    @NotBlank
    private String cnpj;
    @NotBlank
    private String nome;
    private String email;
    private String telefone;
}
