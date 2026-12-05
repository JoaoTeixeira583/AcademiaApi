package com.estudos.Academia.database.model.matricula;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.plano.Plano;
import com.estudos.Academia.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "matriculas")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataInicio;
    private LocalDate dataFim;

    @Enumerated(EnumType.STRING)
    private Status status;

    // fazer relação com aluno
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    // fazer relação com plano
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "plano_id")
    private Plano plano;

    @PrePersist
    protected void iniciarAutomatico(){
        if(this.dataInicio == null){
            this.dataInicio = LocalDate.from(LocalDateTime.now());
        }
        if(this.status == null){
            this.status = Status.ATIVO;
        }
    }
}
