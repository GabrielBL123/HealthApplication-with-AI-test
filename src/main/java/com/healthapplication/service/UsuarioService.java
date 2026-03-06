package com.healthapplication.service;

import com.healthapplication.dto.UsuarioRequestDTO;
import com.healthapplication.dto.UsuarioResponseDTO;
import com.healthapplication.exception.ResourceNotFoundException;
import com.healthapplication.model.Empresa;
import com.healthapplication.model.Setor;
import com.healthapplication.model.Usuario;
import com.healthapplication.repository.EmpresaRepository;
import com.healthapplication.repository.SetorRepository;
import com.healthapplication.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final SetorRepository setorRepository;
    private final EmpresaRepository empresaRepository;

    public List<UsuarioResponseDTO> findAll() {
        return usuarioRepository.findAll().stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public UsuarioResponseDTO findById(UUID id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario not found with id: " + id));
        return toResponseDTO(usuario);
    }

    public List<UsuarioResponseDTO> findBySetor(UUID setorId) {
        return usuarioRepository.findBySetorId(setorId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    @Transactional
    public UsuarioResponseDTO create(UsuarioRequestDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setLogin(dto.getLogin());
        usuario.setPasswordHash(dto.getPasswordHash());
        usuario.setRole(dto.getRole());
        usuario.setCargo(dto.getCargo());
        usuario.setTempoDeTrabalho(dto.getTempoDeTrabalho());
        usuario.setJornada(dto.getJornada());
        if (dto.getSetorId() != null) {
            Setor setor = setorRepository.findById(dto.getSetorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Setor not found with id: " + dto.getSetorId()));
            usuario.setSetor(setor);
        }
        if (dto.getEmpresaId() != null) {
            Empresa empresa = empresaRepository.findById(dto.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa not found with id: " + dto.getEmpresaId()));
            usuario.setEmpresa(empresa);
        }
        return toResponseDTO(usuarioRepository.save(usuario));
    }

    @Transactional
    public UsuarioResponseDTO update(UUID id, UsuarioRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario not found with id: " + id));
        usuario.setLogin(dto.getLogin());
        usuario.setPasswordHash(dto.getPasswordHash());
        usuario.setRole(dto.getRole());
        usuario.setCargo(dto.getCargo());
        usuario.setTempoDeTrabalho(dto.getTempoDeTrabalho());
        usuario.setJornada(dto.getJornada());
        if (dto.getSetorId() != null) {
            Setor setor = setorRepository.findById(dto.getSetorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Setor not found with id: " + dto.getSetorId()));
            usuario.setSetor(setor);
        } else {
            usuario.setSetor(null);
        }
        if (dto.getEmpresaId() != null) {
            Empresa empresa = empresaRepository.findById(dto.getEmpresaId())
                    .orElseThrow(() -> new ResourceNotFoundException("Empresa not found with id: " + dto.getEmpresaId()));
            usuario.setEmpresa(empresa);
        } else {
            usuario.setEmpresa(null);
        }
        return toResponseDTO(usuarioRepository.save(usuario));
    }

    @Transactional
    public void delete(UUID id) {
        if (!usuarioRepository.existsById(id)) {
            throw new ResourceNotFoundException("Usuario not found with id: " + id);
        }
        usuarioRepository.deleteById(id);
    }

    private UsuarioResponseDTO toResponseDTO(Usuario usuario) {
        UsuarioResponseDTO dto = new UsuarioResponseDTO();
        dto.setId(usuario.getId());
        dto.setLogin(usuario.getLogin());
        dto.setRole(usuario.getRole());
        dto.setCargo(usuario.getCargo());
        dto.setTempoDeTrabalho(usuario.getTempoDeTrabalho());
        dto.setJornada(usuario.getJornada());
        if (usuario.getSetor() != null) {
            dto.setSetorId(usuario.getSetor().getId());
            dto.setSetorNome(usuario.getSetor().getNome());
        }
        if (usuario.getEmpresa() != null) {
            dto.setEmpresaId(usuario.getEmpresa().getId());
            dto.setEmpresaNome(usuario.getEmpresa().getNome());
        }
        return dto;
    }
}
