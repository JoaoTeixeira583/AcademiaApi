package com.estudos.Academia.database.model;

import com.estudos.Academia.enums.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;


@Entity
@Table(name = "planos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Plano {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private BigDecimal preco;
    private Integer duracaoDias;

    @Enumerated(EnumType.STRING)
    private Status status;

}
