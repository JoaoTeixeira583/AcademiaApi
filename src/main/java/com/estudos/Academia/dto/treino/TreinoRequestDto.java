package com.estudos.Academia.dto.treino;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TreinoRequestDto {

    @NotBlank
    private String nome;
    @NotBlank
    private String descricao;
    @NotNull
    private Long idAluno;
    @NotNull
    private Long idInstrutor;
}
