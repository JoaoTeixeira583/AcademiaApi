package com.estudos.Academia.dto.plano;

import com.estudos.Academia.enums.Status;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PlanoResponseDto {

    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private Integer duracaoDias;
    private Status status;
}
