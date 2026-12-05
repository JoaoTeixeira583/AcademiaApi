package com.estudos.Academia.service.instrutor;


import com.estudos.Academia.database.model.instrutor.Instrutor;
import com.estudos.Academia.database.repository.instrutor.InstrutorRepository;
import com.estudos.Academia.dto.instrutor.InstrutorRequestDto;
import com.estudos.Academia.dto.instrutor.InstrutorResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.instrutor.InstrutorMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InstrutorService {

    private final InstrutorRepository instrutorRepository;
    private final InstrutorMapper instrutorMapper;

    // para listar os instrutores
    public List<InstrutorResponseDto> listarInstrutor(){
        List<Instrutor> listaInstrutor = instrutorRepository.findAll();

        return listaInstrutor.stream()
                .map(instrutor -> (
                        instrutorMapper.toDto(instrutor)
                ))
                .toList();
    }

    // buscar instrutor por Id
    public Optional<InstrutorResponseDto> buscarInstrutorPorId(Long id){
        Optional<Instrutor> instrutorId = instrutorRepository.findById(id);

        return instrutorId.map(
                instrutor -> instrutorMapper.toDto(instrutor)
        );
    }

    // para cadastro de um instrutor
    public InstrutorResponseDto cadastrarInstrutor(InstrutorRequestDto dto){
        Instrutor instrutor = instrutorRepository.save(instrutorMapper.toEntity(dto));

        return instrutorMapper.toDto(instrutor);
    }

    // atualizar instrutor por Id
    public InstrutorResponseDto atualizarInstrutor(Long id, InstrutorRequestDto dto){
        Instrutor instrutor = instrutorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar instrutor"));

        instrutor.setNome(dto.getNome());
        instrutor.setEmail(dto.getEmail());
        instrutor.setTelefone(dto.getTelefone());
        instrutor.setEspecialidade(dto.getEspecialidade());
        instrutor.setDataContratacao(dto.getDataContratacao());

        Instrutor instrutorAtualizado = instrutorRepository.save(instrutor);


        return instrutorMapper.toDto(instrutorAtualizado);
    }

    // para excluir instrutor por id
    public void deletarInstrutor(Long id){
        if(instrutorRepository.existsById(id)){
            instrutorRepository.deleteById(id);
        } else {
            throw new RecursoNaoEncontradoException("Erro ao deletar instrutor");
        }
    }
}