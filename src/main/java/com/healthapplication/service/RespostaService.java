package com.healthapplication.service;

import com.healthapplication.dto.RespostaRequestDTO;
import com.healthapplication.dto.RespostaResponseDTO;
import com.healthapplication.exception.ResourceNotFoundException;
import com.healthapplication.model.AvaliacaoMensal;
import com.healthapplication.model.Pergunta;
import com.healthapplication.model.Resposta;
import com.healthapplication.repository.AvaliacaoMensalRepository;
import com.healthapplication.repository.PerguntaRepository;
import com.healthapplication.repository.RespostaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RespostaService {

    private final RespostaRepository respostaRepository;
    private final AvaliacaoMensalRepository avaliacaoMensalRepository;
    private final PerguntaRepository perguntaRepository;

    public List<RespostaResponseDTO> findAll() {
        return respostaRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public RespostaResponseDTO findById(UUID id) {
        Resposta resposta = respostaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resposta not found with id: " + id));
        return toResponseDTO(resposta);
    }

    public List<RespostaResponseDTO> findByAvaliacao(UUID avaliacaoId) {
        return respostaRepository.findByAvaliacaoId(avaliacaoId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public RespostaResponseDTO create(RespostaRequestDTO dto) {
        AvaliacaoMensal avaliacao = avaliacaoMensalRepository.findById(dto.getAvaliacaoId())
                .orElseThrow(() -> new ResourceNotFoundException("AvaliacaoMensal not found with id: " + dto.getAvaliacaoId()));
        Pergunta pergunta = perguntaRepository.findById(dto.getPerguntaId())
                .orElseThrow(() -> new ResourceNotFoundException("Pergunta not found with id: " + dto.getPerguntaId()));
        Resposta resposta = new Resposta();
        resposta.setAvaliacao(avaliacao);
        resposta.setPergunta(pergunta);
        resposta.setValor(dto.getValor());
        resposta.setCreatedAt(LocalDateTime.now());
        return toResponseDTO(respostaRepository.save(resposta));
    }

    @Transactional
    public RespostaResponseDTO update(UUID id, RespostaRequestDTO dto) {
        Resposta resposta = respostaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Resposta not found with id: " + id));
        resposta.setValor(dto.getValor());
        return toResponseDTO(respostaRepository.save(resposta));
    }

    @Transactional
    public void delete(UUID id) {
        if (!respostaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Resposta not found with id: " + id);
        }
        respostaRepository.deleteById(id);
    }

    private RespostaResponseDTO toResponseDTO(Resposta resposta) {
        RespostaResponseDTO dto = new RespostaResponseDTO();
        dto.setId(resposta.getId());
        dto.setAvaliacaoId(resposta.getAvaliacao().getId());
        dto.setPerguntaId(resposta.getPergunta().getId());
        dto.setPerguntaTexto(resposta.getPergunta().getTexto());
        dto.setValor(resposta.getValor());
        dto.setCreatedAt(resposta.getCreatedAt());
        return dto;
    }
}
