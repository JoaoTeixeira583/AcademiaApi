package com.estudos.Academia.dto.pagamento;


import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PagamentoRequestDto {
    @NotNull
    private LocalDate dataVencimento;
}
