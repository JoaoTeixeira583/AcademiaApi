package com.estudos.Academia.controller.usuario;

import com.estudos.Academia.dto.usuario.AlterarPerfilUsuarioRequestDto;
import com.estudos.Academia.dto.usuario.UsuarioResponseDto;
import com.estudos.Academia.service.usuario.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioAdminController {

    private final UsuarioService usuarioService;

    // para so mexer a rota de perfil
    @PatchMapping("/{id}/perfil")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponseDto> perfil(@PathVariable Long id, @RequestBody @Valid AlterarPerfilUsuarioRequestDto dto){
        UsuarioResponseDto usuario = usuarioService.alterarPerfil(id, dto);

        return ResponseEntity.ok(usuario);
    }
}
