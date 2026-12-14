package com.estudos.Academia.service.presenca;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.presenca.Presenca;
import com.estudos.Academia.database.repository.aluno.AlunoRepository;
import com.estudos.Academia.database.repository.presenca.PresencaRepository;
import com.estudos.Academia.dto.presenca.PresencaResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.exception.RegraNegocioException;
import com.estudos.Academia.mapper.presenca.PresencaMapper;
import com.estudos.Academia.service.matricula.MatriculaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PresencaService {

    private final PresencaRepository presencaRepository;
    private final AlunoRepository alunoRepository;
    private final MatriculaService matriculaService;
    private final PresencaMapper presencaMapper;

    // para registrar um checkin
    public PresencaResponseDto registrarCheckin(String email){
        Optional<Aluno> alunoEmail = alunoRepository.findByUsuario_Email(email);

        if(alunoEmail.isEmpty()){
            throw new RecursoNaoEncontradoException("A conta autenticada não está associada a um aluno.");
        }
        Aluno aluno = alunoEmail.get();

        boolean matriculaVigente = matriculaService.alunoTemMatriculaVigente(aluno.getId());

        if(!matriculaVigente){
            throw new RegraNegocioException("O aluno não possui matrícula vigente para realizar o check-in.");
        }

        Presenca presenca = new Presenca();
        presenca.setAluno(aluno);
        presenca.setDataHoraCheckin(LocalDateTime.now());

        return presencaMapper.toDto(presencaRepository.save(presenca));
    }

    // metodo para listar presenca do aluno
    public List<PresencaResponseDto> listarPresencasDoAluno(Long idAluno){

        if(alunoRepository.findById(idAluno).isEmpty()){
            throw new RecursoNaoEncontradoException("Aluno não encontrado.");
        }

        List<Presenca> listPresenca = presencaRepository.findByAluno_idOrderByDataHoraCheckinDesc(idAluno);

        return listPresenca.stream()
                .map(presenca -> presencaMapper.toDto(presenca))
                .toList();
    }

    public List<PresencaResponseDto> listarMinhasPresencas(String email){
        Aluno aluno = alunoRepository.findByUsuario_Email(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("A conta autenticada não está associada a um aluno"));

        List<Presenca> listaPresenca = presencaRepository.findByAluno_idOrderByDataHoraCheckinDesc(aluno.getId());

        return listaPresenca.stream()
                .map(presenca -> presencaMapper.toDto(presenca))
                .toList();
    }
}