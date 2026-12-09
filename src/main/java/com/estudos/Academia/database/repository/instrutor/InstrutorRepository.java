package com.estudos.Academia.database.repository.instrutor;

import com.estudos.Academia.database.model.instrutor.Instrutor;
import com.estudos.Academia.database.model.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InstrutorRepository extends JpaRepository<Instrutor,Long> {

    // para ver se o usuario ja esta vinculado com outro instrutor
    boolean existsByUsuario_Id(Long usuarioId);
    // se a conta já está associada a outro instrutor, ignorando o instrutor que você está atualizando.
    boolean existsByUsuario_IdAndIdNot(Long idUsuario, Long idInstrutor);

    Optional<Instrutor> findByUsuario_Email(String email);
}

