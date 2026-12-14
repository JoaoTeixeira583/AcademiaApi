package com.estudos.Academia.dto.ia;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PerguntaIaRequestDto {

    @NotBlank
    private String pergunta;

}
