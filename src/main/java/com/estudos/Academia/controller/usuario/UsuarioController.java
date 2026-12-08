package com.estudos.Academia.controller.usuario;

import com.estudos.Academia.dto.auth.LoginRequestDto;
import com.estudos.Academia.dto.auth.LoginResponseDto;
import com.estudos.Academia.dto.usuario.CadastroUsuarioRequestDto;
import com.estudos.Academia.dto.usuario.UsuarioResponseDto;
import com.estudos.Academia.service.auth.AuthService;
import com.estudos.Academia.service.usuario.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final AuthService authService;

    @PostMapping("/cadastro")
    public ResponseEntity<UsuarioResponseDto> cadastrarUsuario(@RequestBody @Valid CadastroUsuarioRequestDto dto){
        UsuarioResponseDto usuario = usuarioService.cadastrarUsuario(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody @Valid LoginRequestDto dto){
         LoginResponseDto login = authService.login(dto);

         return ResponseEntity.status(HttpStatus.OK).body(login);
    }
}
