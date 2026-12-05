package com.estudos.Academia.database.repository.itemtreino;

import com.estudos.Academia.database.model.itemtreino.ItemTreino;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ItemTreinoRepository extends JpaRepository<ItemTreino,Long> {

    List<ItemTreino> findByTreino_IdOrderByIdAsc(Long treinoId);

}
