package com.estudos.Academia.dto.presenca;


import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PresencaResponseDto {

    private Long id;
    private Long idAluno;
    private LocalDateTime dataHoraCheckin;
}
