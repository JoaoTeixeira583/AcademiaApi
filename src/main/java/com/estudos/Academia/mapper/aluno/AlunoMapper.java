package com.estudos.Academia.mapper.aluno;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.usuario.Usuario;
import com.estudos.Academia.dto.aluno.AlunoRequestDto;
import com.estudos.Academia.dto.aluno.AlunoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class AlunoMapper {

    // metodo para transformar uma entity para dto
    public AlunoResponseDto toDto(Aluno aluno){
        return AlunoResponseDto.builder()
                .id(aluno.getId())
                .nome(aluno.getNome())
                .email(aluno.getEmail())
                .telefone(aluno.getTelefone())
                .dataNascimento(aluno.getDataNascimento())
                .objetivo(aluno.getObjetivo())
                .dataCadastro(aluno.getDataCadastro())
                .status(aluno.getStatus())
                .build();
    }

    // metodo para transformar um dto para entity
    public Aluno toEntity(AlunoRequestDto dto,Usuario usuario){
        Aluno aluno = new Aluno();

        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setTelefone(dto.getTelefone());
        aluno.setDataNascimento(dto.getDataNascimento());
        aluno.setObjetivo(dto.getObjetivo());
        aluno.setUsuario(usuario);

        return aluno;
    }
}
