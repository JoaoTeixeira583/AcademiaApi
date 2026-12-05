package com.estudos.Academia.dto.treino;

import com.estudos.Academia.enums.Status;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TreinoResponseDto {

    private Long id;
    private String nome;
    private String descricao;
    private Status status;
    private LocalDateTime dataCriacao;
    private Long idAluno;
    private Long idInstrutor;

}
