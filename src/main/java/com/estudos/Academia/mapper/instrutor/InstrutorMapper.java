package com.estudos.Academia.mapper.instrutor;


import com.estudos.Academia.database.model.instrutor.Instrutor;
import com.estudos.Academia.database.model.usuario.Usuario;
import com.estudos.Academia.dto.instrutor.InstrutorRequestDto;
import com.estudos.Academia.dto.instrutor.InstrutorResponseDto;
import org.springframework.stereotype.Component;

@Component
public class InstrutorMapper {

    // metodo para transformar uma entity para dto
    public InstrutorResponseDto toDto(Instrutor instrutor){
        return InstrutorResponseDto.builder()
                .id(instrutor.getId())
                .nome(instrutor.getNome())
                .email(instrutor.getEmail())
                .telefone(instrutor.getTelefone())
                .especialidade(instrutor.getEspecialidade())
                .dataContratacao(instrutor.getDataContratacao())
                .status(instrutor.getStatus())
                .build();
    }

    // metodo para transformar um dto para entity
    public Instrutor toEntity(InstrutorRequestDto instrutorRequestDto, Usuario usuario){
        Instrutor instrutor = new Instrutor();

        instrutor.setNome(instrutorRequestDto.getNome());
        instrutor.setEmail(instrutorRequestDto.getEmail());
        instrutor.setTelefone(instrutorRequestDto.getTelefone());
        instrutor.setEspecialidade(instrutorRequestDto.getEspecialidade());
        instrutor.setDataContratacao(instrutorRequestDto.getDataContratacao());

        return instrutor;
    }
}
