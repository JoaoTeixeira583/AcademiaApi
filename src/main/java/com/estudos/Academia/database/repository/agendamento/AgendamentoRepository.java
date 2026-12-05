package com.estudos.Academia.database.repository.agendamento;

import com.estudos.Academia.database.model.agendamento.Agendamento;
import com.estudos.Academia.enums.agendamento.StatusAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    boolean existsByAluno_IdAndAula_IdAndStatus(Long alunoId, Long aulaId, StatusAgendamento status);
    long countByAula_IdAndStatus(Long aulaId, StatusAgendamento status);
    List<Agendamento> findByAluno_IdOrderByDataHoraAgendamentoDesc(Long alunoId);
}
