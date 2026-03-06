package com.healthapplication.repository;

import com.healthapplication.model.Resposta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RespostaRepository extends JpaRepository<Resposta, UUID> {
    List<Resposta> findByAvaliacaoId(UUID avaliacaoId);
}
