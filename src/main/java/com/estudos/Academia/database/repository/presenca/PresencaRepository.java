package com.estudos.Academia.database.repository.presenca;

import com.estudos.Academia.database.model.presenca.Presenca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PresencaRepository extends JpaRepository<Presenca, Long> {

      List<Presenca> findByAluno_idOrderByDataHoraCheckinDesc(Long idAluno);

}
