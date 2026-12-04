package com.estudos.Academia.database.repository;

import com.estudos.Academia.database.model.Presenca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PresencaRepository extends JpaRepository<Presenca, Long> {

      List<Presenca> findByAluno_idOrderByDataHoraCheckinDesc(Long idAluno);

}
