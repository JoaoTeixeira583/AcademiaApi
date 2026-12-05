package com.estudos.Academia.dto.itemtreino;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ItemTreinoResponseDto {

    private Long id;
    private Long idTreino;
    private Long idExercicio;
    private String nomeExercicio;
    private Integer series;
    private Integer repeticoes;
    private BigDecimal carga;

}
