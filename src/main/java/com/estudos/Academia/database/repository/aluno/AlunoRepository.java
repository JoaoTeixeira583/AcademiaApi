package com.estudos.Academia.database.repository.aluno;

import com.estudos.Academia.database.model.aluno.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno,Long>{

      // buscar um aluno pelo email
      Optional<Aluno> findByEmail(String email);

}
