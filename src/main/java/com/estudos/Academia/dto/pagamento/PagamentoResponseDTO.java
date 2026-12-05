package com.estudos.Academia.dto.pagamento;


import com.estudos.Academia.enums.pagamento.StatusPagamento;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class PagamentoResponseDTO {
    private Long id;
    private Long matriculaId;
    private BigDecimal valor;
    private LocalDate dataVencimento;
    private LocalDateTime dataPagamento;
    private StatusPagamento status;
    private boolean atrasado;
}
