package com.estudos.Academia.database.repository.pagamento;

import com.estudos.Academia.database.model.pagamento.Pagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {

    List<Pagamento> findByMatricula_IdOrderByDataVencimentoDesc(Long matriculaId);
}
