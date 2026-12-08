package com.estudos.Academia.mapper.usuario;

import com.estudos.Academia.database.model.usuario.Usuario;
import com.estudos.Academia.dto.usuario.CadastroUsuarioRequestDto;
import com.estudos.Academia.dto.usuario.UsuarioResponseDto;
import com.estudos.Academia.enums.perfil.Perfil;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    // metodo para transformar uma entity para dto
    public UsuarioResponseDto toDto(Usuario usuario){

        return UsuarioResponseDto.builder()
                .id(usuario.getId())
                .email(usuario.getEmail())
                .perfil(usuario.getPerfil())
                .build();
    }

    // metodo para transformar um dto para entity
    // para receber a senha codificada
    public Usuario toEntity(CadastroUsuarioRequestDto dto, String senhaCodificada, Perfil perfil){
        Usuario usuario = new Usuario();

        usuario.setEmail(dto.getEmail());
        usuario.setSenha(senhaCodificada);
        usuario.setPerfil(perfil);

        return usuario;
    }
}
