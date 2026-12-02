package com.estudos.Academia.mapper;



import com.estudos.Academia.database.model.Plano;
import com.estudos.Academia.dto.PlanoRequestDto;
import com.estudos.Academia.dto.PlanoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class PlanoMapper {

    // metodo para transformar uma entity para dto
    public PlanoResponseDto toDto(Plano plano){
        return PlanoResponseDto.builder()
                .id(plano.getId())
                .nome(plano.getNome())
                .descricao(plano.getDescricao())
                .preco(plano.getPreco())
                .duracaoDias(plano.getDuracaoDias())
                .status(plano.getStatus())
                .build();
    }

    // metodo para transformar um dto para entity
    public Plano toEntity(PlanoRequestDto planoRequestDto){
        Plano plano = new Plano();

        plano.setNome(planoRequestDto.getNome());
        plano.setDescricao(planoRequestDto.getDescricao());
        plano.setPreco(planoRequestDto.getPreco());
        plano.setDuracaoDias(planoRequestDto.getDuracaoDias());

        return plano;
    }
}
