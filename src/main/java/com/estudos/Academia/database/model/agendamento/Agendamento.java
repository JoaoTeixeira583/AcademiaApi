package com.estudos.Academia.database.model.agendamento;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.aula.Aula;
import com.estudos.Academia.enums.agendamento.StatusAgendamento;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "agendamentos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataHoraAgendamento;
    @Enumerated(EnumType.STRING)
    private StatusAgendamento status;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id",nullable = false)
    private Aluno aluno;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aula_id",nullable = false)
    private Aula aula;

    @PrePersist
    protected void iniciarAutomatico(){
        if(this.dataHoraAgendamento == null){
            this.dataHoraAgendamento = LocalDateTime.now();
        } if(this.status == null){
            this.status = StatusAgendamento.CONFIRMADO;
        }
    }
}
