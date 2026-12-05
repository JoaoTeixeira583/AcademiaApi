package com.estudos.Academia.mapper;

import com.estudos.Academia.database.model.Agendamento;
import com.estudos.Academia.database.model.Aluno;
import com.estudos.Academia.database.model.Aula;
import com.estudos.Academia.dto.AgendamentoRequestDto;
import com.estudos.Academia.dto.AgendamentoResponseDto;
import com.estudos.Academia.dto.AlunoRequestDto;
import com.estudos.Academia.dto.AlunoResponseDto;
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
