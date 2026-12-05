package com.estudos.Academia.dto.matricula;

import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MatriculaRequestDto {

    @NotNull
    private Long idAluno;
    @NotNull
    private Long idPlano;
}
