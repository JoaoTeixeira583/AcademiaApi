package com.estudos.Academia.dto.avaliacaofisica;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AvaliacaoFisicaResponseDto {

    private Long id;
    private Long idAluno;
    private LocalDate dataAvaliacao;
    private BigDecimal peso;
    private BigDecimal altura;
    private BigDecimal peitoral;
    private BigDecimal cintura;
    private BigDecimal quadril;
    private BigDecimal braco;
    private BigDecimal coxa;
}