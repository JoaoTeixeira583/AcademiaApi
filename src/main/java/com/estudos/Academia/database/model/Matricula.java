package com.estudos.Academia.database.model;

import com.estudos.Academia.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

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
    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    // fazer relação com plano
    @ManyToOne
    @JoinColumn(name = "plano_id")
    private Plano plano;
}
