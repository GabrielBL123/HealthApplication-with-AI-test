package com.healthapplication.repository;

import com.healthapplication.model.Pergunta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PerguntaRepository extends JpaRepository<Pergunta, UUID> {
    List<Pergunta> findByFatorId(UUID fatorId);
}
