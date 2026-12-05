package com.estudos.Academia.dto.avaliacaofisica;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AvaliacaoFisicaRequestDto {

    @NotNull
    @Positive
    private BigDecimal peso;

    @NotNull
    @Positive
    private BigDecimal altura;

    private BigDecimal peitoral;
    private BigDecimal cintura;
    private BigDecimal quadril;
    private BigDecimal braco;
    private BigDecimal coxa;
}
