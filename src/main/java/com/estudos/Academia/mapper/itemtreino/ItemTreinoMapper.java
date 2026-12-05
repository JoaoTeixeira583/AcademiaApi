package com.estudos.Academia.mapper.itemtreino;

import com.estudos.Academia.database.model.exercicio.Exercicio;
import com.estudos.Academia.database.model.itemtreino.ItemTreino;
import com.estudos.Academia.database.model.treino.Treino;
import com.estudos.Academia.dto.itemtreino.ItemTreinoRequestDto;
import com.estudos.Academia.dto.itemtreino.ItemTreinoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class ItemTreinoMapper {

    // metodo para transformar uma entity para dto
    public ItemTreinoResponseDto toDto(ItemTreino itemTreino){

        Long exercicioId = null;
        String nomeExercicio = null;
        Long idTreino = null;
        if(itemTreino.getExercicio() != null){
            exercicioId = itemTreino.getExercicio().getId();
            nomeExercicio = itemTreino.getExercicio().getNome();
        }
        if(itemTreino.getTreino() != null){
            idTreino = itemTreino.getTreino().getId();
        }


        return ItemTreinoResponseDto.builder()
                .id(itemTreino.getId())
                .idTreino(idTreino)
                .idExercicio(exercicioId)
                .nomeExercicio(nomeExercicio)
                .series(itemTreino.getSeries())
                .repeticoes(itemTreino.getRepeticoes())
                .carga(itemTreino.getCarga())
                .build();
    }

    // metodo para transformar um dto para entity
    public ItemTreino toEntity(ItemTreinoRequestDto dto,Exercicio exercicio,Treino treino){
        ItemTreino itemTreino = new ItemTreino();

        itemTreino.setExercicio(exercicio);
        itemTreino.setTreino(treino);
        itemTreino.setSeries(dto.getSeries());
        itemTreino.setRepeticoes(dto.getRepeticoes());
        itemTreino.setCarga(dto.getCarga());

        return itemTreino;
    }
}
