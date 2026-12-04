package com.estudos.Academia.database.repository;

import com.estudos.Academia.database.model.Exercicio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExercicioRepository extends JpaRepository<Exercicio,Long> {
}
