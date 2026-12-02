package com.estudos.Academia.service;


import com.estudos.Academia.database.model.Aluno;
import com.estudos.Academia.database.model.Matricula;
import com.estudos.Academia.database.model.Plano;
import com.estudos.Academia.database.repository.AlunoRepository;
import com.estudos.Academia.database.repository.MatriculaRepository;
import com.estudos.Academia.database.repository.PlanoRepository;
import com.estudos.Academia.dto.MatriculaRequestDto;
import com.estudos.Academia.dto.MatriculaResponseDto;
import com.estudos.Academia.mapper.MatriculaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final AlunoRepository alunoRepository;
    private final PlanoRepository planoRepository;
    private final MatriculaMapper matriculaMapper;

    // para listar os planos
    public List<MatriculaResponseDto> listarMatricula(){
        List<Matricula> listaMatriculas = matriculaRepository.findAll();

        return listaMatriculas.stream()
                .map(matriculas -> (
                    matriculaMapper.toDto(matriculas)
                ))
                .toList();
    }

    // buscar plano por Id
    public Optional<MatriculaResponseDto> buscarMatriculaPorId(Long id){
        Optional<Matricula> matriculaId = matriculaRepository.findById(id);

        return matriculaId.map(
                plano -> matriculaMapper.toDto(plano)
        );
    }

    // para cadastro de um plano
    public MatriculaResponseDto cadastrarMatricula(MatriculaRequestDto dto){
        Aluno aluno = alunoRepository.findById(dto.getIdAluno())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Plano plano = planoRepository.findById(dto.getIdPlano())
                .orElseThrow(() -> new RuntimeException("Plano não encontrado"));

        Matricula matricula = matriculaMapper.toEntity(dto, aluno, plano);

        // calcular a data fim da matricula
        LocalDate dataInicio = LocalDate.now();
        matricula.setDataInicio(dataInicio);
        matricula.setDataFim(dataInicio.plusDays(plano.getDuracaoDias()));

        Matricula matriculaSalva = matriculaRepository.save(matricula);

        return matriculaMapper.toDto(matriculaSalva);
    }

    // atualizar plano por Id
    public MatriculaResponseDto atualizarMatricula(Long id, MatriculaRequestDto dto){
         Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Erro ao encontrar matricula"));

        Aluno aluno = alunoRepository.findById(dto.getIdAluno())
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        Plano plano = planoRepository.findById(dto.getIdPlano())
                .orElseThrow(() -> new RuntimeException("Plano não encontrado"));

        matricula.setAluno(aluno);
        matricula.setPlano(plano);
        matricula.setDataFim(
                matricula.getDataInicio().plusDays(plano.getDuracaoDias())
        );

        Matricula matriculaAtualizada = matriculaRepository.save(matricula);

        return matriculaMapper.toDto(matriculaAtualizada);
    }

    // para plano instrutor por id
    public void deletarMatricula(Long id){
        if(matriculaRepository.existsById(id)){
            matriculaRepository.deleteById(id);
        } else {
            throw new RuntimeException("Erro ao deletar matricula");
        }
    }
}
