package com.estudos.Academia.service.matricula;


import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.matricula.Matricula;
import com.estudos.Academia.database.model.plano.Plano;
import com.estudos.Academia.database.repository.aluno.AlunoRepository;
import com.estudos.Academia.database.repository.matricula.MatriculaRepository;
import com.estudos.Academia.database.repository.plano.PlanoRepository;
import com.estudos.Academia.dto.matricula.MatriculaRequestDto;
import com.estudos.Academia.dto.matricula.MatriculaResponseDto;
import com.estudos.Academia.enums.Status;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.matricula.MatriculaMapper;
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
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado"));

        Plano plano = planoRepository.findById(dto.getIdPlano())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Plano não encontrado"));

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
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar matricula"));

        Aluno aluno = alunoRepository.findById(dto.getIdAluno())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado"));

        Plano plano = planoRepository.findById(dto.getIdPlano())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Plano não encontrado"));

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
            throw new RecursoNaoEncontradoException("Erro ao deletar matricula");
        }
    }

    // para ver se a matricula esta valida no dia de hoje
    public boolean estaVigente(Matricula matricula){
        if(matricula.getStatus() != Status.ATIVO){
            return false;
        }
        if(matricula.getDataInicio() == null || matricula.getDataFim() == null){
            return false;
        }

        // pegar data atual
        LocalDate dataAtual = LocalDate.now();

        // !isBefore(dataInicio) significa que hoje é igual ou posterior ao início.
        // !isAfter(dataFim) significa que hoje é igual ou anterior ao término.
        return !dataAtual.isBefore(matricula.getDataInicio())
                && !dataAtual.isAfter(matricula.getDataFim());
    }

    public boolean alunoTemMatriculaVigente(Long idAluno){
        List<Matricula> listaMatricula = matriculaRepository.findByAluno_IdAndStatus(idAluno, Status.ATIVO);

        // para percorrer cada matricula da lista de matriculas
        for (Matricula matricula:listaMatricula){
            if(estaVigente(matricula)){
                return true;
            }
        }

        return false;
    }
}
