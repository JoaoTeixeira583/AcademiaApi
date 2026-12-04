package com.estudos.Academia.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EquipamentoResponseDto {

    private Long id;
    private String nome;
    private String descricao;
}
