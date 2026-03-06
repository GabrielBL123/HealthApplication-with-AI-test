package com.healthapplication.repository;

import com.healthapplication.model.Setor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SetorRepository extends JpaRepository<Setor, UUID> {
    List<Setor> findByEmpresaId(UUID empresaId);
}
