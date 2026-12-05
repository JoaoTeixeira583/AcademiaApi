package com.estudos.Academia.database.repository;


import com.estudos.Academia.database.model.AvaliacaoFisica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvaliacaoFisicaRepository extends JpaRepository<AvaliacaoFisica, Long> {

    // ter avaliações de um aluno ordenado pela data
    List<AvaliacaoFisica> findByAluno_IdOrderByDataAvaliacaoDesc(Long alunoId);

}
