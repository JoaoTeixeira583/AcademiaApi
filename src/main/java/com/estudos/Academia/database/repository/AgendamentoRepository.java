package com.estudos.Academia.database.repository;

import com.estudos.Academia.database.model.Agendamento;
import com.estudos.Academia.enums.StatusAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    boolean existsByAluno_IdAndAula_IdAndStatus(Long alunoId, Long aulaId, StatusAgendamento status);
    long countByAula_IdAndStatus(Long aulaId, StatusAgendamento status);
    List<Agendamento> findByAluno_IdOrderByDataHoraAgendamentoDesc(Long alunoId);
}
