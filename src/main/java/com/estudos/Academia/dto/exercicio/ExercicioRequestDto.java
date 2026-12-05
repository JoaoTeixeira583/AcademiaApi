package com.estudos.Academia.dto.exercicio;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExercicioRequestDto {

    @NotBlank
    private String nome;
    @NotBlank
    private String descricao;
    @NotBlank
    private String grupoMuscular;
    @NotNull
    private Long equipamentoId;
}
