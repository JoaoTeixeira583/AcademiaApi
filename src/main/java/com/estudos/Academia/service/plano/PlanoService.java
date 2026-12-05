package com.estudos.Academia.service.plano;



import com.estudos.Academia.database.model.plano.Plano;
import com.estudos.Academia.database.repository.plano.PlanoRepository;
import com.estudos.Academia.dto.plano.PlanoRequestDto;
import com.estudos.Academia.dto.plano.PlanoResponseDto;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.mapper.plano.PlanoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PlanoService {

    private final PlanoRepository planoRepository;
    private final PlanoMapper planoMapper;

    // para listar os planos
    public List<PlanoResponseDto> listarPlano(){
        List<Plano> listaPlanos = planoRepository.findAll();

        return listaPlanos.stream()
                .map(planos -> (
                        planoMapper.toDto(planos)
                ))
                .toList();
    }

    // buscar plano por Id
    public Optional<PlanoResponseDto> buscarPlanoPorId(Long id){
        Optional<Plano> planoId = planoRepository.findById(id);

        return planoId.map(
                plano -> planoMapper.toDto(plano)
        );
    }

    // para cadastro de um plano
    public PlanoResponseDto cadastrarPlanos(PlanoRequestDto dto){
        Plano plano = planoRepository.save(planoMapper.toEntity(dto));

        return planoMapper.toDto(plano);
    }

    // atualizar plano por Id
    public PlanoResponseDto atualizarPlano(Long id, PlanoRequestDto dto){
        Plano plano = planoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar plano"));

        plano.setNome(dto.getNome());
        plano.setDescricao(dto.getDescricao());
        plano.setPreco(dto.getPreco());
        plano.setDuracaoDias(dto.getDuracaoDias());

        Plano planoAtualizado = planoRepository.save(plano);


        return planoMapper.toDto(planoAtualizado);
    }

    // para plano instrutor por id
    public void deletarPlano(Long id){
        if(planoRepository.existsById(id)){
            planoRepository.deleteById(id);
        } else {
            throw new RecursoNaoEncontradoException("Erro ao deletar plano");
        }
    }
}