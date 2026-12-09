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
public class AulaInstrutorRequestDto {

    @NotBlank
    private String nome;
    private String descricao;

    @Future
    @NotNull
    private LocalDateTime dataHoraInicio;

    @NotNull
    @Positive
    private Integer duracaoMinutos;

    @NotNull
    @Positive
    private Integer capacidade;
}
