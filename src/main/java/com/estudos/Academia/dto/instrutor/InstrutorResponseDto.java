package com.estudos.Academia.dto.instrutor;

import com.estudos.Academia.enums.Status;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class InstrutorResponseDto {

    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String especialidade;
    private LocalDate dataContratacao;
    private Status status;
}
