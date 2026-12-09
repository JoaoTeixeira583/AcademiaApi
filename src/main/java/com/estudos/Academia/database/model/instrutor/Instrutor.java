package com.estudos.Academia.database.model.instrutor;

import com.estudos.Academia.database.model.usuario.Usuario;
import com.estudos.Academia.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "instrutores")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Instrutor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String email;
    private String telefone;
    private String especialidade;
    private LocalDate dataContratacao;

    @Enumerated(EnumType.STRING)
    private Status status;

    // essa relação serve porque um instrutor e um usuario
    @OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @PrePersist
    protected void iniciarAutomatico(){
        if(this.status == null){
            this.status = Status.ATIVO;
        }
    }
}
