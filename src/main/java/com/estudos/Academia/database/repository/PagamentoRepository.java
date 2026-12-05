package com.estudos.Academia.database.repository;

import com.estudos.Academia.database.model.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

    List<Pagamento> findByMatricula_IdOrderByDataVencimentoDesc(Long matriculaId);
}
