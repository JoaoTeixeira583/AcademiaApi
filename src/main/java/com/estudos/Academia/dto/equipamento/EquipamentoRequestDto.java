package com.estudos.Academia.dto.equipamento;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EquipamentoRequestDto {

    @NotBlank
    private String nome;
    @NotBlank
    private String descricao;
}
