package com.estudos.Academia.database.model.avaliacaofisica;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import com.estudos.Academia.database.model.aluno.Aluno;

@Entity
@Table(name = "avaliacoes_fisicas")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AvaliacaoFisica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataAvaliacao;
    private BigDecimal peso;
    private BigDecimal altura;
    private BigDecimal peitoral;
    private BigDecimal cintura;
    private BigDecimal quadril;
    private BigDecimal braco;
    private BigDecimal coxa;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @PrePersist
    protected void iniciarAutomatico(){
        if(this.dataAvaliacao == null){
            this.dataAvaliacao = LocalDate.now();
        }
    }
}
