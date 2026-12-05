// ItemTreinoService.java
package com.estudos.Academia.service.itemtreino;

import com.estudos.Academia.database.model.exercicio.Exercicio;
import com.estudos.Academia.database.model.itemtreino.ItemTreino;
import com.estudos.Academia.database.model.treino.Treino;
import com.estudos.Academia.database.repository.exercicio.ExercicioRepository;
import com.estudos.Academia.database.repository.itemtreino.ItemTreinoRepository;
import com.estudos.Academia.database.repository.treino.TreinoRepository;
import com.estudos.Academia.dto.itemtreino.ItemTreinoRequestDto;
import com.estudos.Academia.dto.itemtreino.ItemTreinoResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.exception.RegraNegocioException;
import com.estudos.Academia.mapper.itemtreino.ItemTreinoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemTreinoService {

    private final ItemTreinoRepository itemTreinoRepository;
    private final TreinoRepository treinoRepository;
    private final ExercicioRepository exercicioRepository;
    private final ItemTreinoMapper itemTreinoMapper;

    public List<ItemTreinoResponseDto> listarItensDoTreino(Long idTreino) {
        if (!treinoRepository.existsById(idTreino)) {
            throw new RecursoNaoEncontradoException("Treino não encontrado");
        }

        return itemTreinoRepository.findByTreino_IdOrderByIdAsc(idTreino)
                .stream()
                .map(itemTreinoMapper::toDto)
                .toList();
    }

    public ItemTreinoResponseDto adicionarItemAoTreino(
            Long idTreino,
            ItemTreinoRequestDto dto
    ) {
        Treino treino = treinoRepository.findById(idTreino)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Treino não encontrado"));

        Exercicio exercicio = exercicioRepository.findById(dto.getIdExercicio())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Exercício não encontrado"));

        ItemTreino itemTreino = itemTreinoMapper.toEntity(dto, exercicio, treino);
        ItemTreino itemSalvo = itemTreinoRepository.save(itemTreino);

        return itemTreinoMapper.toDto(itemSalvo);
    }

    public ItemTreinoResponseDto atualizarItemDoTreino(
            Long idTreino,
            Long idItem,
            ItemTreinoRequestDto dto
    ) {
        Treino treino = treinoRepository.findById(idTreino)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Treino não encontrado"));

        ItemTreino itemTreino = itemTreinoRepository.findById(idItem)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item do treino não encontrado"));

        if (itemTreino.getTreino() == null
                || !itemTreino.getTreino().getId().equals(treino.getId())) {
            throw new RegraNegocioException("Item não pertence ao treino informado");
        }

        Exercicio exercicio = exercicioRepository.findById(dto.getIdExercicio())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Exercício não encontrado"));

        itemTreino.setExercicio(exercicio);
        itemTreino.setSeries(dto.getSeries());
        itemTreino.setRepeticoes(dto.getRepeticoes());
        itemTreino.setCarga(dto.getCarga());

        ItemTreino itemAtualizado = itemTreinoRepository.save(itemTreino);

        return itemTreinoMapper.toDto(itemAtualizado);
    }

    public void removerItemDoTreino(Long idTreino, Long idItem) {
        Treino treino = treinoRepository.findById(idTreino)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Treino não encontrado"));

        ItemTreino itemTreino = itemTreinoRepository.findById(idItem)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item do treino não encontrado"));

        if (itemTreino.getTreino() == null
                || !itemTreino.getTreino().getId().equals(treino.getId())) {
            throw new RegraNegocioException("Item não pertence ao treino informado");
        }

        itemTreinoRepository.delete(itemTreino);
    }
}