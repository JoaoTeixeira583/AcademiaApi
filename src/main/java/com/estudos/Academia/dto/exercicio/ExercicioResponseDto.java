package com.estudos.Academia.dto.exercicio;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExercicioResponseDto {

    private Long id;
    private String nome;
    private String descricao;
    private String grupoMuscular;
    private Long equipamentoId;
}
