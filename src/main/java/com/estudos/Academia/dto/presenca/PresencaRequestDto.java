package com.estudos.Academia.dto.presenca;


import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PresencaRequestDto {

    @NotNull
    private Long idAluno;
}
