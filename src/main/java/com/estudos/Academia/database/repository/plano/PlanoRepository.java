package com.estudos.Academia.database.repository.plano;

import com.estudos.Academia.database.model.plano.Plano;
import com.estudos.Academia.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlanoRepository extends JpaRepository<Plano,Long> {

    // para consultar uma lista de planos com status ativos
    List<Plano> findByStatus(Status status);
}
