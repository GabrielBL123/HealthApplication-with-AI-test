package com.healthapplication.repository;

import com.healthapplication.model.AvaliacaoMensal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AvaliacaoMensalRepository extends JpaRepository<AvaliacaoMensal, UUID> {
    List<AvaliacaoMensal> findByUsuarioId(UUID usuarioId);
    Optional<AvaliacaoMensal> findByUsuarioIdAndCompetencia(UUID usuarioId, String competencia);
    List<AvaliacaoMensal> findBySetorIdAndCompetencia(UUID setorId, String competencia);
}
