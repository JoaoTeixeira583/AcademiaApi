package com.estudos.Academia.database.model.presenca;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import com.estudos.Academia.database.model.aluno.Aluno;

@Entity
@Table(name = "presencas")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Presenca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    // para colocar a horario e data
    private LocalDateTime dataHoraCheckin;
}
