package com.healthapplication.dto;

import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SetorAverageDTO {
    private UUID setorId;
    private String setorNome;
    private String competencia;
    private Long totalRespondentes;
    private List<FatorMediaDTO> fatores;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FatorMediaDTO {
        private UUID fatorId;
        private String fatorNome;
        private Double mediaValor;
    }
}
