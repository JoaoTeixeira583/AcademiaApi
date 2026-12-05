package com.estudos.Academia.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AgendamentoRequestDto {

    @NotNull
    @Positive
    private Long aulaId;
}
