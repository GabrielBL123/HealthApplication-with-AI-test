package com.healthapplication.service;

import com.healthapplication.dto.EmpresaRequestDTO;
import com.healthapplication.dto.EmpresaResponseDTO;
import com.healthapplication.exception.ResourceNotFoundException;
import com.healthapplication.model.Empresa;
import com.healthapplication.repository.EmpresaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    public List<EmpresaResponseDTO> findAll() {
        return empresaRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public EmpresaResponseDTO findById(UUID id) {
        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa not found with id: " + id));
        return toResponseDTO(empresa);
    }

    @Transactional
    public EmpresaResponseDTO create(EmpresaRequestDTO dto) {
        Empresa empresa = new Empresa();
        empresa.setCnpj(dto.getCnpj());
        empresa.setNome(dto.getNome());
        empresa.setEmail(dto.getEmail());
        empresa.setTelefone(dto.getTelefone());
        return toResponseDTO(empresaRepository.save(empresa));
    }

    @Transactional
    public EmpresaResponseDTO update(UUID id, EmpresaRequestDTO dto) {
        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Empresa not found with id: " + id));
        empresa.setCnpj(dto.getCnpj());
        empresa.setNome(dto.getNome());
        empresa.setEmail(dto.getEmail());
        empresa.setTelefone(dto.getTelefone());
        return toResponseDTO(empresaRepository.save(empresa));
    }

    @Transactional
    public void delete(UUID id) {
        if (!empresaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Empresa not found with id: " + id);
        }
        empresaRepository.deleteById(id);
    }

    private EmpresaResponseDTO toResponseDTO(Empresa empresa) {
        EmpresaResponseDTO dto = new EmpresaResponseDTO();
        dto.setId(empresa.getId());
        dto.setCnpj(empresa.getCnpj());
        dto.setNome(empresa.getNome());
        dto.setEmail(empresa.getEmail());
        dto.setTelefone(empresa.getTelefone());
        return dto;
    }
}
