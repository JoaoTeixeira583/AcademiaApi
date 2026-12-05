package com.estudos.Academia.mapper.equipamento;

import com.estudos.Academia.database.model.equipamento.Equipamento;
import com.estudos.Academia.dto.equipamento.EquipamentoRequestDto;
import com.estudos.Academia.dto.equipamento.EquipamentoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class EquipamentoMapper {

    // metodo para transformar uma entity para dto
    public EquipamentoResponseDto toDto(Equipamento equipamento){
        return EquipamentoResponseDto.builder()
                .id(equipamento.getId())
                .nome(equipamento.getNome())
                .descricao(equipamento.getDescricao())
                .build();
    }

    // metodo para transformar um dto para entity
    public Equipamento toEntity(EquipamentoRequestDto equipamentoRequestDto){
        Equipamento equipamento = new Equipamento();

        equipamento.setNome(equipamentoRequestDto.getNome());
        equipamento.setDescricao(equipamentoRequestDto.getDescricao());

        return equipamento;
    }
}
