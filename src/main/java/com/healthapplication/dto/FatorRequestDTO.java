package com.healthapplication.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FatorRequestDTO {
    @NotBlank
    private String nome;
}
