package com.estudos.Academia.service.agendamento;

import com.estudos.Academia.database.model.agendamento.Agendamento;
import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.aula.Aula;
import com.estudos.Academia.database.repository.agendamento.AgendamentoRepository;
import com.estudos.Academia.database.repository.aluno.AlunoRepository;
import com.estudos.Academia.database.repository.aula.AulaRepository;
import com.estudos.Academia.dto.agendamento.AgendamentoRequestDto;
import com.estudos.Academia.dto.agendamento.AgendamentoResponseDto;
import com.estudos.Academia.enums.agendamento.StatusAgendamento;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.exception.RegraNegocioException;
import com.estudos.Academia.mapper.agendamento.AgendamentoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final AgendamentoMapper agendamentoMapper;
    private final AlunoRepository alunoRepository;
    private final AulaRepository aulaRepository;

    public AgendamentoResponseDto agendarAluno(String email,AgendamentoRequestDto dto){
        Aluno aluno = alunoRepository.findByUsuario_Email(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("A conta autenticada não está associada a um aluno."));

        Aula aula = aulaRepository.findById(dto.getAulaId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar aula"));

        boolean agendamentoDuplicado = agendamentoRepository.existsByAluno_IdAndAula_IdAndStatus(aluno.getId(), dto.getAulaId(), StatusAgendamento.CONFIRMADO);

        if(agendamentoDuplicado){
            throw new RegraNegocioException("o aluno já tem uma reserva confirmada para essa aula.");
        }

        long quantidadeAgendamentosConfirmados = agendamentoRepository.countByAula_IdAndStatus(dto.getAulaId(), StatusAgendamento.CONFIRMADO);

        if(quantidadeAgendamentosConfirmados >= aula.getCapacidade()){
            throw new RegraNegocioException("Não há vagas disponíveis para essa aula.");
        }
        // para verificar se a aula e ainda e futura
        if(aula.getDataHoraInicio() == null
                || !aula.getDataHoraInicio().isAfter(LocalDateTime.now())
        ){
            throw new RegraNegocioException("Não é possível agendar uma aula que já começou ou passou.");
        }

        Agendamento agendamento = agendamentoMapper.toEntity(dto,aluno,aula);
        Agendamento agendamentoSalvo = agendamentoRepository.save(agendamento);
        return agendamentoMapper.toDto(agendamentoSalvo);
    }

    public List<AgendamentoResponseDto> listarAgendamentosDoAluno(String email){
        Aluno aluno = alunoRepository.findByUsuario_Email(email)
                .orElseThrow(()-> new RecursoNaoEncontradoException("A conta autenticada não está associada a um aluno"));

        List<Agendamento> listaAgendamento = agendamentoRepository.findByAluno_IdOrderByDataHoraAgendamentoDesc(aluno.getId());

        return listaAgendamento.stream()
                .map(agendamento -> agendamentoMapper.toDto(agendamento))
                .toList();
    }

    public AgendamentoResponseDto cancelarAgendamento(String email,Long idAgendamento){
        Agendamento agendamento = agendamentoRepository.findById(idAgendamento)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar agendamento"));

        Aluno aluno = alunoRepository.findByUsuario_Email(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("A conta autenticada não está associada a um aluno"));

        if(!agendamento.getAluno().getId().equals(aluno.getId())){
            throw new RegraNegocioException("Este agendamento não pertence ao aluno informado.");
        }
        if(!agendamento.getStatus().equals(StatusAgendamento.CONFIRMADO)){
            throw new RegraNegocioException("Este agendamento não está confirmado e não pode ser cancelado.");
        }


        agendamento.setStatus(StatusAgendamento.CANCELADO);
        Agendamento agendamentoSalvo = agendamentoRepository.save(agendamento);
        return agendamentoMapper.toDto(agendamentoSalvo);
    }
}