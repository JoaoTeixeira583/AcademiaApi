package com.estudos.Academia.service.aluno;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.repository.aluno.AlunoRepository;
import com.estudos.Academia.dto.aluno.AlunoRequestDto;
import com.estudos.Academia.dto.aluno.AlunoResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.aluno.AlunoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final AlunoMapper alunoMapper;

    // para listar os alunos
    public List<AlunoResponseDto> listarAlunos(){
        List<Aluno> listaAluno = alunoRepository.findAll();

        return listaAluno.stream()
                .map(aluno -> (
                        alunoMapper.toDto(aluno)
                ))
                .toList();
    }

    // buscar aluno por Id
    public Optional<AlunoResponseDto> buscarAlunoPorId(Long id){
        Optional<Aluno> alunoId = alunoRepository.findById(id);

        return alunoId.map(
                aluno -> alunoMapper.toDto(aluno)
        );
    }

    // para cadastro de um aluno
    public AlunoResponseDto cadastrarAluno(AlunoRequestDto dto){
        Aluno aluno = alunoRepository.save(alunoMapper.toEntity(dto));

        return alunoMapper.toDto(aluno);
    }

    // atualizar aluno por Id
    public AlunoResponseDto atualizarAluno(Long id, AlunoRequestDto dto){
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar aluno"));

        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setTelefone(dto.getTelefone());
        aluno.setDataNascimento(dto.getDataNascimento());
        aluno.setObjetivo(dto.getObjetivo());

        Aluno alunoAtualizado = alunoRepository.save(aluno);

        return alunoMapper.toDto(alunoAtualizado);
    }

    // para exluir aluno por id
    public void deletarAluno(Long id){
        if(alunoRepository.existsById(id)){
            alunoRepository.deleteById(id);
        } else {
            throw new RecursoNaoEncontradoException("Erro ao deletar aluno");
        }
    }
}