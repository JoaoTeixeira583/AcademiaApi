package com.estudos.Academia.mapper;

import com.estudos.Academia.database.model.Matricula;
import com.estudos.Academia.database.model.Pagamento;
import com.estudos.Academia.dto.PagamentoRequestDto;
import com.estudos.Academia.dto.PagamentoResponseDTO;
import com.estudos.Academia.enums.StatusPagamento;
import org.springframework.stereotype.Component;

@Component
public class PagamentoMapper {

    // metodo para transformar uma entity para dto
    public PagamentoResponseDTO toDto(Pagamento pagamento) {

        Long matriculaId = null;
        if (pagamento.getMatricula() != null) {
            matriculaId = pagamento.getMatricula().getId();
        }

        return PagamentoResponseDTO.builder()
                .id(pagamento.getId())
                .matriculaId(matriculaId)
                .valor(pagamento.getValor())
                .dataVencimento(pagamento.getDataVencimento())
                .dataPagamento(pagamento.getDataPagamento())
                .status(pagamento.getStatus())
                .atrasado(pagamento.isAtrasado())
                .build();
    }

    // metodo para transformar um dto para entity
    public Pagamento toEntity(PagamentoRequestDto dto, Matricula matricula) {
        Pagamento pagamento = new Pagamento();

        pagamento.setMatricula(matricula);
        pagamento.setValor(matricula.getPlano().getPreco());
        pagamento.setDataVencimento(dto.getDataVencimento());
        pagamento.setStatus(StatusPagamento.PENDENTE);
        pagamento.setDataPagamento(null);

        return pagamento;
    }
}