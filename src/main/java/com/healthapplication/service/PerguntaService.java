package com.healthapplication.service;

import com.healthapplication.dto.PerguntaRequestDTO;
import com.healthapplication.dto.PerguntaResponseDTO;
import com.healthapplication.exception.ResourceNotFoundException;
import com.healthapplication.model.Fator;
import com.healthapplication.model.Pergunta;
import com.healthapplication.repository.FatorRepository;
import com.healthapplication.repository.PerguntaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PerguntaService {

    private final PerguntaRepository perguntaRepository;
    private final FatorRepository fatorRepository;

    public List<PerguntaResponseDTO> findAll() {
        return perguntaRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public PerguntaResponseDTO findById(UUID id) {
        Pergunta pergunta = perguntaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pergunta not found with id: " + id));
        return toResponseDTO(pergunta);
    }

    public List<PerguntaResponseDTO> findByFator(UUID fatorId) {
        return perguntaRepository.findByFatorId(fatorId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public PerguntaResponseDTO create(PerguntaRequestDTO dto) {
        Fator fator = fatorRepository.findById(dto.getFatorId())
                .orElseThrow(() -> new ResourceNotFoundException("Fator not found with id: " + dto.getFatorId()));
        Pergunta pergunta = new Pergunta();
        pergunta.setFator(fator);
        pergunta.setTexto(dto.getTexto());
        pergunta.setOrdem(dto.getOrdem());
        pergunta.setAtiva(dto.getAtiva() != null ? dto.getAtiva() : true);
        return toResponseDTO(perguntaRepository.save(pergunta));
    }

    @Transactional
    public PerguntaResponseDTO update(UUID id, PerguntaRequestDTO dto) {
        Pergunta pergunta = perguntaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pergunta not found with id: " + id));
        Fator fator = fatorRepository.findById(dto.getFatorId())
                .orElseThrow(() -> new ResourceNotFoundException("Fator not found with id: " + dto.getFatorId()));
        pergunta.setFator(fator);
        pergunta.setTexto(dto.getTexto());
        pergunta.setOrdem(dto.getOrdem());
        if (dto.getAtiva() != null) {
            pergunta.setAtiva(dto.getAtiva());
        }
        return toResponseDTO(perguntaRepository.save(pergunta));
    }

    @Transactional
    public void delete(UUID id) {
        if (!perguntaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Pergunta not found with id: " + id);
        }
        perguntaRepository.deleteById(id);
    }

    private PerguntaResponseDTO toResponseDTO(Pergunta pergunta) {
        PerguntaResponseDTO dto = new PerguntaResponseDTO();
        dto.setId(pergunta.getId());
        dto.setFatorId(pergunta.getFator().getId());
        dto.setFatorNome(pergunta.getFator().getNome());
        dto.setTexto(pergunta.getTexto());
        dto.setOrdem(pergunta.getOrdem());
        dto.setAtiva(pergunta.getAtiva());
        return dto;
    }
}
