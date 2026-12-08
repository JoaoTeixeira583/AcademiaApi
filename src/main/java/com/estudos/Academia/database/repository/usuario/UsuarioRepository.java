package com.estudos.Academia.database.repository.usuario;

import com.estudos.Academia.database.model.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Long> {

    // buscar o email do usuario
    Optional<Usuario> findByEmail(String email);

    // verificar se o e-mail já está cadastrado
    boolean existsByEmail(String email);
}
