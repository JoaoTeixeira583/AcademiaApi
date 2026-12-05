package com.estudos.Academia.mapper.presenca;


import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.presenca.Presenca;
import com.estudos.Academia.dto.presenca.PresencaResponseDto;
import org.springframework.stereotype.Component;

@Component
public class PresencaMapper {

    // metodo para transformar uma entity para dto
    public PresencaResponseDto toDto(Presenca presenca){
        return PresencaResponseDto.builder()
                .id(presenca.getId())
                .idAluno(presenca.getAluno().getId())
                .dataHoraCheckin(presenca.getDataHoraCheckin())
                .build();
    }

    // metodo para transformar um dto para entity
    public Presenca toEntity(Aluno aluno){
        Presenca presenca = new Presenca();

        presenca.setAluno(aluno);

        return presenca;
    }
}
