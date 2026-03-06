package com.healthapplication.service;

import com.healthapplication.dto.AvaliacaoMensalRequestDTO;
import com.healthapplication.dto.AvaliacaoMensalResponseDTO;
import com.healthapplication.exception.DuplicateEvaluationException;
import com.healthapplication.exception.ResourceNotFoundException;
import com.healthapplication.model.AvaliacaoMensal;
import com.healthapplication.model.Usuario;
import com.healthapplication.repository.AvaliacaoMensalRepository;
import com.healthapplication.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AvaliacaoMensalService {

    private final AvaliacaoMensalRepository avaliacaoMensalRepository;
    private final UsuarioRepository usuarioRepository;

    public List<AvaliacaoMensalResponseDTO> findAll() {
        return avaliacaoMensalRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public AvaliacaoMensalResponseDTO findById(UUID id) {
        AvaliacaoMensal avaliacao = avaliacaoMensalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AvaliacaoMensal not found with id: " + id));
        return toResponseDTO(avaliacao);
    }

    public List<AvaliacaoMensalResponseDTO> findByUsuario(UUID usuarioId) {
        return avaliacaoMensalRepository.findByUsuarioId(usuarioId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public AvaliacaoMensalResponseDTO create(AvaliacaoMensalRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario not found with id: " + dto.getUsuarioId()));

        avaliacaoMensalRepository.findByUsuarioIdAndCompetencia(dto.getUsuarioId(), dto.getCompetencia())
                .ifPresent(existing -> {
                    throw new DuplicateEvaluationException(
                            "Evaluation already exists for usuario " + dto.getUsuarioId() + " and competencia " + dto.getCompetencia());
                });

        if (usuario.getSetor() == null) {
            throw new ResourceNotFoundException("Usuario does not have a sector assigned");
        }

        AvaliacaoMensal avaliacao = new AvaliacaoMensal();
        avaliacao.setUsuario(usuario);
        avaliacao.setCompetencia(dto.getCompetencia());
        avaliacao.setCreatedAt(LocalDateTime.now());
        avaliacao.setIsActive(true);
        avaliacao.setSetor(usuario.getSetor());
        avaliacao.setEmpresa(usuario.getEmpresa());

        return toResponseDTO(avaliacaoMensalRepository.save(avaliacao));
    }

    @Transactional
    public AvaliacaoMensalResponseDTO update(UUID id, AvaliacaoMensalRequestDTO dto) {
        AvaliacaoMensal avaliacao = avaliacaoMensalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("AvaliacaoMensal not found with id: " + id));
        if (!avaliacao.getCompetencia().equals(dto.getCompetencia())) {
            avaliacaoMensalRepository
                    .findByUsuarioIdAndCompetencia(avaliacao.getUsuario().getId(), dto.getCompetencia())
                    .ifPresent(existing -> {
                        throw new DuplicateEvaluationException(
                                "Evaluation already exists for usuario " + avaliacao.getUsuario().getId()
                                        + " and competencia " + dto.getCompetencia());
                    });
        }
        avaliacao.setCompetencia(dto.getCompetencia());
        return toResponseDTO(avaliacaoMensalRepository.save(avaliacao));
    }

    @Transactional
    public void delete(UUID id) {
        if (!avaliacaoMensalRepository.existsById(id)) {
            throw new ResourceNotFoundException("AvaliacaoMensal not found with id: " + id);
        }
        avaliacaoMensalRepository.deleteById(id);
    }

    private AvaliacaoMensalResponseDTO toResponseDTO(AvaliacaoMensal avaliacao) {
        AvaliacaoMensalResponseDTO dto = new AvaliacaoMensalResponseDTO();
        dto.setId(avaliacao.getId());
        dto.setUsuarioId(avaliacao.getUsuario().getId());
        dto.setUsuarioLogin(avaliacao.getUsuario().getLogin());
        dto.setCompetencia(avaliacao.getCompetencia());
        dto.setCreatedAt(avaliacao.getCreatedAt());
        dto.setSubmittedAt(avaliacao.getSubmittedAt());
        dto.setIsActive(avaliacao.getIsActive());
        if (avaliacao.getSetor() != null) {
            dto.setSetorId(avaliacao.getSetor().getId());
            dto.setSetorNome(avaliacao.getSetor().getNome());
        }
        if (avaliacao.getEmpresa() != null) {
            dto.setEmpresaId(avaliacao.getEmpresa().getId());
            dto.setEmpresaNome(avaliacao.getEmpresa().getNome());
        }
        return dto;
    }
}
