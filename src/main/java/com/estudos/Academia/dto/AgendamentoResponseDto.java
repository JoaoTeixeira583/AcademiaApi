package com.estudos.Academia.dto;

import com.estudos.Academia.enums.StatusAgendamento;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AgendamentoResponseDto {

    private Long id;
    private Long idAluno;
    private Long idAula;
    private LocalDateTime dataHoraAgendamento;
    private StatusAgendamento status;
}

