package com.estudos.Academia.database.model.itemtreino;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import com.estudos.Academia.database.model.exercicio.Exercicio;
import com.estudos.Academia.database.model.treino.Treino;

@Entity
@Table(name = "itens_treinos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ItemTreino {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer series;
    private Integer repeticoes;
    private BigDecimal carga;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "treino_id")
    private Treino treino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "exercicio_id")
    private Exercicio exercicio;
}
