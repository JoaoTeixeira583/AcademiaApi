package com.estudos.Academia.dto.matricula;

import com.estudos.Academia.enums.Status;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatriculaResponseDto {

    private Long id;
    private Long idAluno;
    private Long idPlano;
    private LocalDate dataInicio;
    private LocalDate dataFim;
    private Status status;
}
