package com.healthapplication.service;

import com.healthapplication.dto.SetorRequestDTO;
import com.healthapplication.dto.SetorResponseDTO;
import com.healthapplication.exception.ResourceNotFoundException;
import com.healthapplication.model.Empresa;
import com.healthapplication.model.Setor;
import com.healthapplication.repository.EmpresaRepository;
import com.healthapplication.repository.SetorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SetorService {

    private final SetorRepository setorRepository;
    private final EmpresaRepository empresaRepository;

    public List<SetorResponseDTO> findAll() {
        return setorRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public SetorResponseDTO findById(UUID id) {
        Setor setor = setorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Setor not found with id: " + id));
        return toResponseDTO(setor);
    }

    public List<SetorResponseDTO> findByEmpresa(UUID empresaId) {
        return setorRepository.findByEmpresaId(empresaId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public SetorResponseDTO create(SetorRequestDTO dto) {
        Empresa empresa = empresaRepository.findById(dto.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa not found with id: " + dto.getEmpresaId()));
        Setor setor = new Setor();
        setor.setNome(dto.getNome());
        setor.setEmpresa(empresa);
        return toResponseDTO(setorRepository.save(setor));
    }

    @Transactional
    public SetorResponseDTO update(UUID id, SetorRequestDTO dto) {
        Setor setor = setorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Setor not found with id: " + id));
        Empresa empresa = empresaRepository.findById(dto.getEmpresaId())
                .orElseThrow(() -> new ResourceNotFoundException("Empresa not found with id: " + dto.getEmpresaId()));
        setor.setNome(dto.getNome());
        setor.setEmpresa(empresa);
        return toResponseDTO(setorRepository.save(setor));
    }

    @Transactional
    public void delete(UUID id) {
        if (!setorRepository.existsById(id)) {
            throw new ResourceNotFoundException("Setor not found with id: " + id);
        }
        setorRepository.deleteById(id);
    }

    private SetorResponseDTO toResponseDTO(Setor setor) {
        SetorResponseDTO dto = new SetorResponseDTO();
        dto.setId(setor.getId());
        dto.setNome(setor.getNome());
        dto.setEmpresaId(setor.getEmpresa().getId());
        dto.setEmpresaNome(setor.getEmpresa().getNome());
        return dto;
    }
}
