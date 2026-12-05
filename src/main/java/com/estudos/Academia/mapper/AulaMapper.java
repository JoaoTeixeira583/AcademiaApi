package com.estudos.Academia.mapper;

import com.estudos.Academia.database.model.Aula;
import com.estudos.Academia.database.model.Instrutor;
import com.estudos.Academia.dto.AulaRequestDto;
import com.estudos.Academia.dto.AulaResponseDto;
import org.springframework.stereotype.Component;

@Component
public class AulaMapper {

    // metodo para transformar uma entity para dto
    public AulaResponseDto toDto(Aula aula) {

        Long idInstrutor = null;
        if (aula.getInstrutor() != null) {
            idInstrutor = aula.getInstrutor().getId();
        }

        return AulaResponseDto.builder()
                .id(aula.getId())
                .nome(aula.getNome())
                .descricao(aula.getDescricao())
                .dataHoraInicio(aula.getDataHoraInicio())
                .duracaoMinutos(aula.getDuracaoMinutos())
                .capacidade(aula.getCapacidade())
                .idInstrutor(idInstrutor)
                .build();
    }

    // metodo para transformar um dto para entity
    public Aula toEntity(AulaRequestDto dto, Instrutor instrutor) {
        Aula aula = new Aula();

        aula.setInstrutor(instrutor);
        aula.setNome(dto.getNome());
        aula.setDescricao(dto.getDescricao());
        aula.setDataHoraInicio(dto.getDataHoraInicio());
        aula.setDuracaoMinutos(dto.getDuracaoMinutos());
        aula.setCapacidade(dto.getCapacidade());

        return aula;
    }
}