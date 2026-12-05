package com.estudos.Academia.service.equipamento;


import com.estudos.Academia.database.model.equipamento.Equipamento;
import com.estudos.Academia.database.repository.equipamento.EquipamentoRepository;
import com.estudos.Academia.dto.equipamento.EquipamentoRequestDto;
import com.estudos.Academia.dto.equipamento.EquipamentoResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.equipamento.EquipamentoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EquipamentoService {

    private final EquipamentoRepository equipamentoRepository;
    private final EquipamentoMapper equipamentoMapper;


    public List<EquipamentoResponseDto> listarEquipamentos(){
        List<Equipamento> listaEquipamento = equipamentoRepository.findAll();

        return listaEquipamento.stream()
                .map(equipamento -> equipamentoMapper.toDto(equipamento))
                .toList();
    }


    public Optional<EquipamentoResponseDto> buscarEquipamentoPorId(Long id){
        Optional<Equipamento> equipamentoId = equipamentoRepository.findById(id);

        return equipamentoId.map(
                equipamento -> equipamentoMapper.toDto(equipamento)
        );
    }


    public EquipamentoResponseDto cadastrarEquipamento(EquipamentoRequestDto dto){
        Equipamento equipamento = equipamentoRepository.save(equipamentoMapper.toEntity(dto));

        return equipamentoMapper.toDto(equipamento);
    }


    public EquipamentoResponseDto atualizarEquipamento(Long id, EquipamentoRequestDto dto){
        Equipamento equipamento = equipamentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar equipamento"));

        equipamento.setNome(dto.getNome());
        equipamento.setDescricao(dto.getDescricao());

        Equipamento equipamentoAtualizado = equipamentoRepository.save(equipamento);

        return equipamentoMapper.toDto(equipamentoAtualizado);
    }


    public void deletarEquipamento(Long id){
        if(equipamentoRepository.existsById(id)){
            equipamentoRepository.deleteById(id);
        } else {
            throw new RecursoNaoEncontradoException("Erro ao deletar equipamento");
        }
    }
}