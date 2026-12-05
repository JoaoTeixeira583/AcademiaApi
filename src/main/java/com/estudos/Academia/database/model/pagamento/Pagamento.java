package com.estudos.Academia.database.model.pagamento;

import com.estudos.Academia.database.model.matricula.Matricula;
import com.estudos.Academia.enums.pagamento.StatusPagamento;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagamentos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Pagamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private BigDecimal valor;

    private LocalDate dataVencimento;


    private LocalDateTime dataPagamento;

    @Enumerated(EnumType.STRING)
    private StatusPagamento status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matricula_id")
    private Matricula matricula;

    @PrePersist
    protected void iniciarAutomatico(){
        if(this.status == null){
            this.status = StatusPagamento.PENDENTE;
        }
    }

    public boolean isAtrasado(){
        return status == StatusPagamento.PENDENTE
                && dataVencimento.isBefore(LocalDate.now());
    }
}