package com.estudos.Academia.mapper.avaliacaofisica;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.avaliacaofisica.AvaliacaoFisica;
import com.estudos.Academia.dto.avaliacaofisica.AvaliacaoFisicaRequestDto;
import com.estudos.Academia.dto.avaliacaofisica.AvaliacaoFisicaResponseDto;
import org.springframework.stereotype.Component;

@Component
public class AvaliacaoFisicaMapper {

    // metodo para transformar uma entity para dto
    public AvaliacaoFisicaResponseDto toDto(AvaliacaoFisica avaliacao) {

        Long idAluno = null;
        if (avaliacao.getAluno() != null) {
            idAluno = avaliacao.getAluno().getId();
        }

        return AvaliacaoFisicaResponseDto.builder()
                .id(avaliacao.getId())
                .idAluno(idAluno)
                .dataAvaliacao(avaliacao.getDataAvaliacao())
                .peso(avaliacao.getPeso())
                .altura(avaliacao.getAltura())
                .peitoral(avaliacao.getPeitoral())
                .cintura(avaliacao.getCintura())
                .quadril(avaliacao.getQuadril())
                .braco(avaliacao.getBraco())
                .coxa(avaliacao.getCoxa())
                .build();
    }

    // metodo para transformar um dto para entity
    public AvaliacaoFisica toEntity(AvaliacaoFisicaRequestDto dto, Aluno aluno) {
        AvaliacaoFisica avaliacao = new AvaliacaoFisica();

        avaliacao.setAluno(aluno);
        avaliacao.setPeso(dto.getPeso());
        avaliacao.setAltura(dto.getAltura());
        avaliacao.setPeitoral(dto.getPeitoral());
        avaliacao.setCintura(dto.getCintura());
        avaliacao.setQuadril(dto.getQuadril());
        avaliacao.setBraco(dto.getBraco());
        avaliacao.setCoxa(dto.getCoxa());

        return avaliacao;
    }
}