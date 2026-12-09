package com.estudos.Academia.mapper.aula;

import com.estudos.Academia.database.model.aula.Aula;
import com.estudos.Academia.database.model.instrutor.Instrutor;
import com.estudos.Academia.dto.aula.AulaInstrutorRequestDto;
import com.estudos.Academia.dto.aula.AulaRequestDto;
import com.estudos.Academia.dto.aula.AulaResponseDto;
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
    public Aula toEntity(AulaInstrutorRequestDto aulaInstrutorRequestDto, Instrutor instrutor) {
        Aula aula = new Aula();

        aula.setInstrutor(instrutor);
        aula.setNome(aulaInstrutorRequestDto.getNome());
        aula.setDescricao(aulaInstrutorRequestDto.getDescricao());
        aula.setDataHoraInicio(aulaInstrutorRequestDto.getDataHoraInicio());
        aula.setDuracaoMinutos(aulaInstrutorRequestDto.getDuracaoMinutos());
        aula.setCapacidade(aulaInstrutorRequestDto.getCapacidade());

        return aula;
    }

    // metodo para transformar um dto para entity
    public Aula toEntityAdmin(AulaRequestDto dto, Instrutor instrutor) {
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