package com.estudos.Academia.service;

import com.estudos.Academia.database.model.Aluno;
import com.estudos.Academia.database.model.AvaliacaoFisica;
import com.estudos.Academia.database.repository.AlunoRepository;
import com.estudos.Academia.database.repository.AvaliacaoFisicaRepository;
import com.estudos.Academia.dto.AvaliacaoFisicaRequestDto;
import com.estudos.Academia.dto.AvaliacaoFisicaResponseDto;
import com.estudos.Academia.mapper.AvaliacaoFisicaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AvaliacaoFisicaService {

    private final AvaliacaoFisicaRepository avaliacaoFisicaRepository;
    private final AvaliacaoFisicaMapper avaliacaoFisicaMapper;
    private final AlunoRepository alunoRepository;

    public AvaliacaoFisicaResponseDto registrarAvaliacao(Long idAluno, AvaliacaoFisicaRequestDto dto){
        Aluno aluno = alunoRepository.findById(idAluno)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar aluno"));

        AvaliacaoFisica avaliacaoFisica = avaliacaoFisicaRepository.save(avaliacaoFisicaMapper.toEntity(dto,aluno));

        return avaliacaoFisicaMapper.toDto(avaliacaoFisica);
    }

    public List<AvaliacaoFisicaResponseDto> listarAvaliacoesDoAluno(Long idAluno){
        Aluno aluno = alunoRepository.findById(idAluno)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar aluno"));

        List<AvaliacaoFisica> listaAvaliacaoFisica = avaliacaoFisicaRepository.findByAluno_IdOrderByDataAvaliacaoDesc(idAluno);

        return listaAvaliacaoFisica.stream()
                .map(avalicaoFisica -> avaliacaoFisicaMapper.toDto(avalicaoFisica))
                .toList();
    }
}
