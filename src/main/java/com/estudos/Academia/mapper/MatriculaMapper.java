package com.estudos.Academia.mapper;


import com.estudos.Academia.database.model.Aluno;
import com.estudos.Academia.database.model.Matricula;
import com.estudos.Academia.database.model.Plano;
import com.estudos.Academia.dto.MatriculaRequestDto;
import com.estudos.Academia.dto.MatriculaResponseDto;
import org.springframework.stereotype.Component;

@Component
public class MatriculaMapper {

    // metodo para transformar uma entity para dto
    public MatriculaResponseDto toDto(Matricula matricula) {
        return MatriculaResponseDto.builder()
                .id(matricula.getId())
                .idAluno(matricula.getAluno().getId())
                .idPlano(matricula.getPlano().getId())
                .dataInicio(matricula.getDataInicio())
                .dataFim(matricula.getDataFim())
                .status(matricula.getStatus())
                .build();
    }

    // metodo para transformar um dto para entity
    public Matricula toEntity(
            MatriculaRequestDto dto,
            Aluno aluno,
            Plano plano
    ) {
        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setPlano(plano);

        return matricula;
    }
}
