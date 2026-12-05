package com.estudos.Academia.database.model.treino;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.instrutor.Instrutor;
import com.estudos.Academia.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Entity
@Table(name = "treinos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Treino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private LocalDateTime dataCriacao;

    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "instrutor_id")
    private Instrutor instrutor;

    @PrePersist
    protected void iniciarAutomatico(){
        if(this.dataCriacao == null){
            this.dataCriacao = LocalDateTime.now();
        }
        if(this.status == null){
            this.status = Status.ATIVO;
        }
    }
}
