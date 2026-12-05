package com.estudos.Academia.dto.itemtreino;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemTreinoRequestDto {

    @NotNull
    private Long idExercicio;
    @Positive
    @NotNull
    private Integer series;
    @Positive
    @NotNull
    private Integer repeticoes;
    @PositiveOrZero
    private BigDecimal carga;
}
