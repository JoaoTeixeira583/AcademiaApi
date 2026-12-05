package com.estudos.Academia.service.avaliacaofisica;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.avaliacaofisica.AvaliacaoFisica;
import com.estudos.Academia.database.repository.aluno.AlunoRepository;
import com.estudos.Academia.database.repository.avaliacaofisica.AvaliacaoFisicaRepository;
import com.estudos.Academia.dto.avaliacaofisica.AvaliacaoFisicaRequestDto;
import com.estudos.Academia.dto.avaliacaofisica.AvaliacaoFisicaResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.avaliacaofisica.AvaliacaoFisicaMapper;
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
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar aluno"));

        AvaliacaoFisica avaliacaoFisica = avaliacaoFisicaRepository.save(avaliacaoFisicaMapper.toEntity(dto,aluno));

        return avaliacaoFisicaMapper.toDto(avaliacaoFisica);
    }

    public List<AvaliacaoFisicaResponseDto> listarAvaliacoesDoAluno(Long idAluno){
        Aluno aluno = alunoRepository.findById(idAluno)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar aluno"));

        List<AvaliacaoFisica> listaAvaliacaoFisica = avaliacaoFisicaRepository.findByAluno_IdOrderByDataAvaliacaoDesc(idAluno);

        return listaAvaliacaoFisica.stream()
                .map(avalicaoFisica -> avaliacaoFisicaMapper.toDto(avalicaoFisica))
                .toList();
    }
}