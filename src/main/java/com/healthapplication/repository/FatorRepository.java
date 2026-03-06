package com.healthapplication.repository;

import com.healthapplication.model.Fator;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface FatorRepository extends JpaRepository<Fator, UUID> {
}
