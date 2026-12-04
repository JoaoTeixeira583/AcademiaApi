package com.estudos.Academia.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiErrorResponse {

    private LocalDateTime dataHorarioErro;
    private int status;
    private String erro;
    private String mensagem;
    private String path;
}
