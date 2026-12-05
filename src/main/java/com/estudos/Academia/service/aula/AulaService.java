package com.estudos.Academia.service.aula;

import com.estudos.Academia.database.model.aula.Aula;
import com.estudos.Academia.database.model.instrutor.Instrutor;
import com.estudos.Academia.database.repository.aula.AulaRepository;
import com.estudos.Academia.database.repository.instrutor.InstrutorRepository;
import com.estudos.Academia.dto.aula.AulaRequestDto;
import com.estudos.Academia.dto.aula.AulaResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.aula.AulaMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class AulaService {

    private final AulaRepository aulaRepository;
    private final AulaMapper aulaMapper;
    private final InstrutorRepository instrutorRepository;

    public List<AulaResponseDto> listarProximasAulas(){
        List<Aula> listaAulas = aulaRepository.findByDataHoraInicioAfterOrderByDataHoraInicioAsc(LocalDateTime.now());

        return listaAulas.stream()
                .map(aula -> aulaMapper.toDto(aula))
                .toList();
    }

    public AulaResponseDto criarAula(AulaRequestDto dto){
        Instrutor instrutor = instrutorRepository.findById(dto.getIdInstrutor())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar instrutor"));

        Aula aula = aulaRepository.save(aulaMapper.toEntity(dto, instrutor));

        return aulaMapper.toDto(aula);
    }

    public Optional<AulaResponseDto> buscarPorId(Long id){
        return aulaRepository.findById(id)
                .map(aula -> aulaMapper.toDto(aula));
    }

    public AulaResponseDto atualizarAula(Long id, AulaRequestDto dto){
        Aula aula = aulaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar aula"));

        Instrutor instrutor = instrutorRepository.findById(dto.getIdInstrutor())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar instrutor"));

        aula.setNome(dto.getNome());
        aula.setDescricao(dto.getDescricao());
        aula.setDataHoraInicio(dto.getDataHoraInicio());
        aula.setDuracaoMinutos(dto.getDuracaoMinutos());
        aula.setCapacidade(dto.getCapacidade());
        aula.setInstrutor(instrutor);

        return aulaMapper.toDto(aulaRepository.save(aula));
    }
}