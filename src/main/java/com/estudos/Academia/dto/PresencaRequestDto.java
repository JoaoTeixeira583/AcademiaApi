package com.estudos.Academia.dto;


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
