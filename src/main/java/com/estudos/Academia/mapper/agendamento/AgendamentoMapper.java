package com.estudos.Academia.mapper.agendamento;

import com.estudos.Academia.database.model.agendamento.Agendamento;
import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.aula.Aula;
import com.estudos.Academia.dto.agendamento.AgendamentoRequestDto;
import com.estudos.Academia.dto.agendamento.AgendamentoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class AgendamentoMapper {

    // metodo para transformar uma entity para dto
    public AgendamentoResponseDto toDto(Agendamento agendamento){

        Long idAluno = null;
        Long idAula = null;
        if(agendamento.getAluno() != null){
            idAluno = agendamento.getAluno().getId();
        }
        if(agendamento.getAula() != null){
            idAula = agendamento.getAula().getId();
        }

        return AgendamentoResponseDto.builder()
                .id(agendamento.getId())
                .idAluno(idAluno)
                .idAula(idAula)
                .dataHoraAgendamento(agendamento.getDataHoraAgendamento())
                .status(agendamento.getStatus())
                .build();
    }

    // metodo para transformar um dto para entity
    public Agendamento toEntity(AgendamentoRequestDto dto, Aluno aluno, Aula aula){
       Agendamento agendamento = new Agendamento();


       agendamento.setAluno(aluno);
       agendamento.setAula(aula);

       return agendamento;
    }
}
