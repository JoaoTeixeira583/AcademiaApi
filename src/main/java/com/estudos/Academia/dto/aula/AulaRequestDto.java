package com.estudos.Academia.dto.aula;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AulaRequestDto {

    @NotBlank
    private String nome;

    private String descricao;

    @NotNull
    @Future
    private LocalDateTime dataHoraInicio;

    @NotNull
    @Positive
    private Integer duracaoMinutos;

    @NotNull
    @Positive
    private Integer capacidade;

    @NotNull
    private Long idInstrutor;
}