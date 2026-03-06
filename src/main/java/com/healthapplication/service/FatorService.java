package com.healthapplication.service;

import com.healthapplication.dto.FatorRequestDTO;
import com.healthapplication.dto.FatorResponseDTO;
import com.healthapplication.exception.ResourceNotFoundException;
import com.healthapplication.model.Fator;
import com.healthapplication.repository.FatorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class FatorService {

    private final FatorRepository fatorRepository;

    public List<FatorResponseDTO> findAll() {
        return fatorRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public FatorResponseDTO findById(UUID id) {
        Fator fator = fatorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fator not found with id: " + id));
        return toResponseDTO(fator);
    }

    @Transactional
    public FatorResponseDTO create(FatorRequestDTO dto) {
        Fator fator = new Fator();
        fator.setNome(dto.getNome());
        return toResponseDTO(fatorRepository.save(fator));
    }

    @Transactional
    public FatorResponseDTO update(UUID id, FatorRequestDTO dto) {
        Fator fator = fatorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fator not found with id: " + id));
        fator.setNome(dto.getNome());
        return toResponseDTO(fatorRepository.save(fator));
    }

    @Transactional
    public void delete(UUID id) {
        if (!fatorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Fator not found with id: " + id);
        }
        fatorRepository.deleteById(id);
    }

    private FatorResponseDTO toResponseDTO(Fator fator) {
        FatorResponseDTO dto = new FatorResponseDTO();
        dto.setId(fator.getId());
        dto.setNome(fator.getNome());
        return dto;
    }
}
