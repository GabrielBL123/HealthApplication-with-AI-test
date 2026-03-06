package com.healthapplication.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "avaliacao_mensal", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"usuario_id", "competencia"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvaliacaoMensal {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    @NotNull
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "empresa_id")
    private Empresa empresa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "setor_id", nullable = false)
    @NotNull
    private Setor setor;

    @Column(nullable = false)
    @NotBlank
    private String competencia;

    private LocalDateTime createdAt;

    private LocalDateTime submittedAt;

    @Column(columnDefinition = "boolean default true")
    private Boolean isActive = true;

    @OneToMany(mappedBy = "avaliacao", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @com.fasterxml.jackson.annotation.JsonIgnore
    private List<Resposta> respostas = new ArrayList<>();
}
