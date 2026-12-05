package com.estudos.Academia.dto.aula;

import lombok.*;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AulaResponseDto {

    private Long id;
    private String nome;
    private String descricao;
    private LocalDateTime dataHoraInicio;
    private Integer duracaoMinutos;
    private Integer capacidade;
    private Long idInstrutor;
}