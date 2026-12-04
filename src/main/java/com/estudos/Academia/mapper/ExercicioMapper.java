package com.estudos.Academia.mapper;

import com.estudos.Academia.database.model.Equipamento;
import com.estudos.Academia.database.model.Exercicio;
import com.estudos.Academia.dto.ExercicioRequestDto;
import com.estudos.Academia.dto.ExercicioResponseDto;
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
    public Exercicio toEntity(ExercicioRequestDto exercicioRequestDto){
        Exercicio exercicio = new Exercicio();

        Equipamento equipamento = null;
        if(exercicio.getEquipamento() != null){
            equipamento = exercicio.getEquipamento();
        }

        exercicio.setNome(exercicioRequestDto.getNome());
        exercicio.setDescricao(exercicioRequestDto.getDescricao());
        exercicio.setGrupoMuscular(exercicioRequestDto.getGrupoMuscular());
        exercicio.setEquipamento(equipamento);

        return exercicio;
    }
}
