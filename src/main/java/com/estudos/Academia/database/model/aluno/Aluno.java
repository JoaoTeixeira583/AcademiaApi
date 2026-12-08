package com.estudos.Academia.database.model.aluno;

import com.estudos.Academia.database.model.usuario.Usuario;
import com.estudos.Academia.enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "alunos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String nome;
    private String email;
    private String telefone;
    private LocalDate dataNascimento;
    private String objetivo;
    private LocalDateTime dataCadastro;

    // para colocar o enum em String
    @Enumerated(EnumType.STRING)
    private Status status;

    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // para preenche antes de ser inserida pela primeira vez no banco de dados
    @PrePersist
    protected void iniciarAutomatico(){
        if(this.dataCadastro == null){
            this.dataCadastro = LocalDateTime.now();
        }
        if(this.status == null){
            this.status = Status.ATIVO;
        }
    }

}
