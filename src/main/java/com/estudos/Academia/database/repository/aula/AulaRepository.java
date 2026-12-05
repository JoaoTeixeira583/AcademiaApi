package com.estudos.Academia.database.repository.aula;

import com.estudos.Academia.database.model.aula.Aula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AulaRepository extends JpaRepository<Aula, Long> {

    List<Aula> findByDataHoraInicioAfterOrderByDataHoraInicioAsc(LocalDateTime momento);
}