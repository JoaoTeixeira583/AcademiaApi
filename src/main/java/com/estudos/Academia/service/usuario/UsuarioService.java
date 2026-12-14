package com.estudos.Academia.service.usuario;

import com.estudos.Academia.database.model.usuario.Usuario;
import com.estudos.Academia.database.repository.usuario.UsuarioRepository;
import com.estudos.Academia.dto.usuario.AlterarPerfilUsuarioRequestDto;
import com.estudos.Academia.dto.usuario.CadastroUsuarioRequestDto;
import com.estudos.Academia.dto.usuario.UsuarioResponseDto;
import com.estudos.Academia.enums.perfil.Perfil;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.exception.RegraNegocioException;
import com.estudos.Academia.mapper.usuario.UsuarioMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    public UsuarioResponseDto cadastrarUsuario(CadastroUsuarioRequestDto dto){

        if(usuarioRepository.existsByEmail(dto.getEmail())){
            throw new RegraNegocioException("Já existe um usuário cadastrado com este e-mail");
        }
        Usuario usuario = usuarioRepository.save(usuarioMapper.toEntity(dto,passwordEncoder.encode(dto.getSenha()), Perfil.ALUNO));

        return usuarioMapper.toDto(usuario);
    }

    public UsuarioResponseDto alterarPerfil(Long id, AlterarPerfilUsuarioRequestDto dto){
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar o usuario"));

        usuario.setPerfil(dto.getPerfil());

        Usuario usuarioInstrutor = usuarioRepository.save(usuario);

        return usuarioMapper.toDto(usuarioInstrutor);
    }
}
