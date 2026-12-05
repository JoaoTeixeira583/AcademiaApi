package com.estudos.Academia.mapper.treino;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.instrutor.Instrutor;
import com.estudos.Academia.database.model.treino.Treino;
import com.estudos.Academia.dto.treino.TreinoRequestDto;
import com.estudos.Academia.dto.treino.TreinoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class TreinoMapper {

    // metodo para transformar uma entity para dto
    public TreinoResponseDto toDto(Treino treino){

        Long alunoId = null;
        if(treino.getAluno() != null){
            alunoId = treino.getAluno().getId();
        }
        Long instrutoId = null;
        if(treino.getInstrutor() != null){
            instrutoId = treino.getInstrutor().getId();
        }

        return TreinoResponseDto.builder()
                .id(treino.getId())
                .nome(treino.getNome())
                .descricao(treino.getDescricao())
                .status(treino.getStatus())
                .dataCriacao(treino.getDataCriacao())
                .idAluno(alunoId)
                .idInstrutor(instrutoId)
                .build();
    }

    // metodo para transformar um dto para entity
    public Treino toEntity(TreinoRequestDto dto, Aluno aluno, Instrutor instrutor){
        Treino treino = new Treino();

        treino.setNome(dto.getNome());
        treino.setDescricao(dto.getDescricao());
        treino.setAluno(aluno);
        treino.setInstrutor(instrutor);

        return treino;
    }
}
