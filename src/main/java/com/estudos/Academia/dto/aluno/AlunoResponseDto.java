package com.estudos.Academia.dto.aluno;

import com.estudos.Academia.enums.Status;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AlunoResponseDto {

    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private LocalDate dataNascimento;
    private String objetivo;
    private LocalDateTime dataCadastro;
    private Status status;
}
