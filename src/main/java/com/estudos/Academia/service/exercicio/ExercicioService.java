package com.estudos.Academia.service.exercicio;


import com.estudos.Academia.database.model.equipamento.Equipamento;
import com.estudos.Academia.database.model.exercicio.Exercicio;
import com.estudos.Academia.database.repository.equipamento.EquipamentoRepository;
import com.estudos.Academia.database.repository.exercicio.ExercicioRepository;
import com.estudos.Academia.dto.exercicio.ExercicioRequestDto;
import com.estudos.Academia.dto.exercicio.ExercicioResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.exercicio.ExercicioMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ExercicioService {

    private final ExercicioRepository exercicioRepository;
    private final ExercicioMapper exercicioMapper;
    private final EquipamentoRepository equipamentoRepository;


    public List<ExercicioResponseDto> listarExercicios(){
        List<Exercicio> listaExercicio = exercicioRepository.findAll();

        return listaExercicio.stream()
                .map(exercicio -> exercicioMapper.toDto(exercicio))
                .toList();
    }


    public Optional<ExercicioResponseDto> buscarExerciciosPorId(Long id){
        Optional<Exercicio> exercicioId = exercicioRepository.findById(id);

        return exercicioId.map(
                exercicio -> exercicioMapper.toDto(exercicio)
        );
    }


    public ExercicioResponseDto cadastrarExercicio(ExercicioRequestDto dto){
        Equipamento equipamento = null;

        if(dto.getEquipamentoId() != null){
            equipamento = equipamentoRepository.findById(dto.getEquipamentoId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado"));
        }

        Exercicio exercicio = exercicioRepository.save(exercicioMapper.toEntity(dto,equipamento));

        return exercicioMapper.toDto(exercicio);
    }


    public ExercicioResponseDto atualizarExercicios(Long id, ExercicioRequestDto dto){
        Exercicio exercicio = exercicioRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar exercicios"));

        Equipamento equipamento = null;

        if(dto.getEquipamentoId() != null){
            equipamento = equipamentoRepository.findById(dto.getEquipamentoId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Equipamento não encontrado"));
        }

        exercicio.setNome(dto.getNome());
        exercicio.setDescricao(dto.getDescricao());
        exercicio.setGrupoMuscular(dto.getGrupoMuscular());
        exercicio.setEquipamento(equipamento);

        Exercicio exercicioAtualizado = exercicioRepository.save(exercicio);

        return exercicioMapper.toDto(exercicioAtualizado);
    }


    public void deletarExercicio(Long id){
        if(exercicioRepository.existsById(id)){
            exercicioRepository.deleteById(id);
        } else {
            throw new RecursoNaoEncontradoException("Erro ao deletar exercicio");
        }
    }
}