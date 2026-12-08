package com.estudos.Academia.service.aluno;

import com.estudos.Academia.database.model.aluno.Aluno;
import com.estudos.Academia.database.model.usuario.Usuario;
import com.estudos.Academia.database.repository.aluno.AlunoRepository;
import com.estudos.Academia.database.repository.usuario.UsuarioRepository;
import com.estudos.Academia.dto.aluno.AlunoRequestDto;
import com.estudos.Academia.dto.aluno.AlunoResponseDto;
import com.estudos.Academia.enums.perfil.Perfil;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.exception.RegraNegocioException;
import com.estudos.Academia.mapper.aluno.AlunoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final AlunoMapper alunoMapper;
    private final UsuarioRepository userRepository;

    // para listar os alunos
    public List<AlunoResponseDto> listarAlunos(){
        List<Aluno> listaAluno = alunoRepository.findAll();

        return listaAluno.stream()
                .map(aluno -> (
                        alunoMapper.toDto(aluno)
                ))
                .toList();
    }

    // buscar aluno por Id
    public Optional<AlunoResponseDto> buscarAlunoPorId(Long id){
        Optional<Aluno> alunoId = alunoRepository.findById(id);

        return alunoId.map(
                aluno -> alunoMapper.toDto(aluno)
        );
    }

    // para cadastro de um aluno
    public AlunoResponseDto cadastrarAluno(AlunoRequestDto dto){
        Usuario usuario = userRepository.findById(dto.getUsuarioId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuario não encontrado"));

        if(usuario.getPerfil() != Perfil.ALUNO){
            throw new RegraNegocioException("conta informada não possui o perfil de aluno.");
        }

        Aluno aluno = alunoRepository.save(alunoMapper.toEntity(dto,usuario));

        return alunoMapper.toDto(aluno);
    }

    // atualizar aluno por Id
    public AlunoResponseDto atualizarAluno(Long id, AlunoRequestDto dto){
        Aluno aluno = alunoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar aluno"));

        Usuario usuario = userRepository.findById(dto.getUsuarioId())
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar o usuario"));

        if(usuario.getPerfil() != Perfil.ALUNO){
            throw new RegraNegocioException("conta informada não possui o perfil de aluno.");
        }

        aluno.setNome(dto.getNome());
        aluno.setEmail(dto.getEmail());
        aluno.setTelefone(dto.getTelefone());
        aluno.setDataNascimento(dto.getDataNascimento());
        aluno.setObjetivo(dto.getObjetivo());
        aluno.setUsuario(usuario);

        Aluno alunoAtualizado = alunoRepository.save(aluno);

        return alunoMapper.toDto(alunoAtualizado);
    }

    // para exluir aluno por id
    public void deletarAluno(Long id){
        if(alunoRepository.existsById(id)){
            alunoRepository.deleteById(id);
        } else {
            throw new RecursoNaoEncontradoException("Erro ao deletar aluno");
        }
    }
}