package com.estudos.Academia.database.repository.matricula;


import com.estudos.Academia.database.model.matricula.Matricula;
import com.estudos.Academia.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula,Long> {

    // que encontra matrículas pelo o aluno id e relaciona o status
    List<Matricula> findByAluno_IdAndStatus(Long alunoId, Status status);

}
