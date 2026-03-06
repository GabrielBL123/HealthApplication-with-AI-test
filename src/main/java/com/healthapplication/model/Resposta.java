package com.healthapplication.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "resposta", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"avaliacao_id", "pergunta_id"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Resposta {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "avaliacao_id", nullable = false)
    @NotNull
    private AvaliacaoMensal avaliacao;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pergunta_id", nullable = false)
    @NotNull
    private Pergunta pergunta;

    @Column(nullable = false, columnDefinition = "INTEGER CHECK (valor >= 1 AND valor <= 5)")
    @NotNull
    @Min(1)
    @Max(5)
    private Integer valor;

    private LocalDateTime createdAt;
}
