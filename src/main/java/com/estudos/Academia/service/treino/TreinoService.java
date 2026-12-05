package com.estudos.Academia.service.treino;


import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.instrutor.Instrutor;
import com.estudos.Academia.database.model.treino.Treino;
import com.estudos.Academia.database.repository.aluno.AlunoRepository;
import com.estudos.Academia.database.repository.instrutor.InstrutorRepository;
import com.estudos.Academia.database.repository.treino.TreinoRepository;
import com.estudos.Academia.dto.treino.TreinoRequestDto;
import com.estudos.Academia.dto.treino.TreinoResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.treino.TreinoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TreinoService {

    private final TreinoRepository treinoRepository;
    private final TreinoMapper treinoMapper;
    private final AlunoRepository alunoRepository;
    private final InstrutorRepository instrutorRepository;


    public List<TreinoResponseDto> listarTreinos(){
        List<Treino> listaTreino = treinoRepository.findAll();

        return listaTreino.stream()
                .map(treino -> treinoMapper.toDto(treino))
                .toList();
    }


    public Optional<TreinoResponseDto> buscarTreinosPorId(Long id){
        Optional<Treino> treinoId = treinoRepository.findById(id);

        return treinoId.map(
                treino -> treinoMapper.toDto(treino)
        );
    }


    public TreinoResponseDto cadastrarTreinos(TreinoRequestDto dto){
        Aluno aluno = null;
        Instrutor instrutor = null;

        if(dto.getIdAluno() != null){
            aluno = alunoRepository.findById(dto.getIdAluno())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado"));
        }
        if(dto.getIdInstrutor() != null){
            instrutor = instrutorRepository.findById(dto.getIdInstrutor())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Instrutor não encontrado"));
        }

        Treino treino = treinoRepository.save(treinoMapper.toEntity(dto,aluno,instrutor));

        return treinoMapper.toDto(treino);
    }


    public TreinoResponseDto atualizarTreinos(Long id, TreinoRequestDto dto){
        Treino treino = treinoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar treino"));

        Aluno aluno = null;
        Instrutor instrutor = null;

        if(dto.getIdAluno() != null){
            aluno = alunoRepository.findById(dto.getIdAluno())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado"));
        }
        if(dto.getIdInstrutor() != null){
            instrutor = instrutorRepository.findById(dto.getIdInstrutor())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Instrutor não encontrado"));
        }

        treino.setNome(dto.getNome());
        treino.setDescricao(dto.getDescricao());
        treino.setInstrutor(instrutor);
        treino.setAluno(aluno);

        Treino treinoAtualizado = treinoRepository.save(treino);

        return treinoMapper.toDto(treinoAtualizado);
    }


    public void deletarTreinos(Long id){
        if(treinoRepository.existsById(id)){
            treinoRepository.deleteById(id);
        } else {
            throw new RecursoNaoEncontradoException("Erro ao deletar treino");
        }
    }
}