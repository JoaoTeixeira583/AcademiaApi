package com.estudos.Academia.mapper.exercicio;

import com.estudos.Academia.database.model.equipamento.Equipamento;
import com.estudos.Academia.database.model.exercicio.Exercicio;
import com.estudos.Academia.dto.exercicio.ExercicioRequestDto;
import com.estudos.Academia.dto.exercicio.ExercicioResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ExercicioMapper {

    // metodo para transformar uma entity para dto
    public ExercicioResponseDto toDto(Exercicio exercicio){

        Long equipamentoId = null;
        if(exercicio.getEquipamento() != null){
            equipamentoId = exercicio.getEquipamento().getId();
        }

        return ExercicioResponseDto.builder()
                .id(exercicio.getId())
                .nome(exercicio.getNome())
                .descricao(exercicio.getDescricao())
                .grupoMuscular(exercicio.getGrupoMuscular())
                .equipamentoId(equipamentoId)
                .build();
    }

    // metodo para transformar um dto para entity
    public Exercicio toEntity(ExercicioRequestDto exercicioRequestDto,Equipamento equipamento){
        Exercicio exercicio = new Exercicio();
        exercicio.setNome(exercicioRequestDto.getNome());
        exercicio.setDescricao(exercicioRequestDto.getDescricao());
        exercicio.setGrupoMuscular(exercicioRequestDto.getGrupoMuscular());
        exercicio.setEquipamento(equipamento);

        return exercicio;
    }
}
