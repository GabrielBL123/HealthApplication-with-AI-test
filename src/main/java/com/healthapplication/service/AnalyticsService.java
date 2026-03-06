package com.healthapplication.service;

import com.healthapplication.dto.SetorAverageDTO;
import com.healthapplication.exception.ResourceNotFoundException;
import com.healthapplication.model.AvaliacaoMensal;
import com.healthapplication.model.Fator;
import com.healthapplication.model.Resposta;
import com.healthapplication.repository.AvaliacaoMensalRepository;
import com.healthapplication.repository.FatorRepository;
import com.healthapplication.repository.RespostaRepository;
import com.healthapplication.repository.SetorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final SetorRepository setorRepository;
    private final AvaliacaoMensalRepository avaliacaoMensalRepository;
    private final RespostaRepository respostaRepository;
    private final FatorRepository fatorRepository;

    @Transactional(readOnly = true)
    public SetorAverageDTO getSetorAverage(UUID setorId, String competencia) {
        var setor = setorRepository.findById(setorId)
                .orElseThrow(() -> new ResourceNotFoundException("Setor not found with id: " + setorId));

        List<AvaliacaoMensal> avaliacoes = avaliacaoMensalRepository.findBySetorIdAndCompetencia(setorId, competencia);

        long totalRespondentes = avaliacoes.size();

        List<Resposta> allRespostas = avaliacoes.stream()
                .flatMap(av -> respostaRepository.findByAvaliacaoId(av.getId()).stream())
                .collect(Collectors.toList());

        Map<UUID, List<Resposta>> byFator = new HashMap<>();
        for (Resposta r : allRespostas) {
            UUID fatorId = r.getPergunta().getFator().getId();
            byFator.computeIfAbsent(fatorId, k -> new ArrayList<>()).add(r);
        }

        List<Fator> fatores = fatorRepository.findAll();
        List<SetorAverageDTO.FatorMediaDTO> fatorMedias = new ArrayList<>();
        for (Fator fator : fatores) {
            List<Resposta> respostas = byFator.getOrDefault(fator.getId(), Collections.emptyList());
            if (!respostas.isEmpty()) {
                double media = respostas.stream()
                        .mapToInt(Resposta::getValor)
                        .average()
                        .orElse(0.0);
                fatorMedias.add(new SetorAverageDTO.FatorMediaDTO(fator.getId(), fator.getNome(), media));
            }
        }

        SetorAverageDTO result = new SetorAverageDTO();
        result.setSetorId(setorId);
        result.setSetorNome(setor.getNome());
        result.setCompetencia(competencia);
        result.setTotalRespondentes(totalRespondentes);
        result.setFatores(fatorMedias);
        return result;
    }
}
