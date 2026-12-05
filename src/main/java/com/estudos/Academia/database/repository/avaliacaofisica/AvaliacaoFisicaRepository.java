package com.estudos.Academia.database.repository.avaliacaofisica;


import com.estudos.Academia.database.model.avaliacaofisica.AvaliacaoFisica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvaliacaoFisicaRepository extends JpaRepository<AvaliacaoFisica, Long> {

    // ter avaliações de um aluno ordenado pela data
    List<AvaliacaoFisica> findByAluno_IdOrderByDataAvaliacaoDesc(Long alunoId);

}
