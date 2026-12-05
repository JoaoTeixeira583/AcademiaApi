package com.estudos.Academia.controller.aluno;

import com.estudos.Academia.dto.aluno.AlunoRequestDto;
import com.estudos.Academia.dto.aluno.AlunoResponseDto;
import com.estudos.Academia.service.aluno.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService alunoService;

    @GetMapping
    public ResponseEntity<List<AlunoResponseDto>> listarAlunos(){
        List<AlunoResponseDto> listaAlunos = alunoService.listarAlunos();

        return ResponseEntity.ok(listaAlunos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponseDto> buscarAluno(@PathVariable Long id){
        Optional<AlunoResponseDto> alunoId = alunoService.buscarAlunoPorId(id);

        if(alunoId.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(alunoId.get());
    }

    @PostMapping
    public ResponseEntity<AlunoResponseDto> cadastrarAluno(@RequestBody @Valid AlunoRequestDto alunoRequestDto){
        AlunoResponseDto aluno = alunoService.cadastrarAluno(alunoRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(aluno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AlunoResponseDto> atualizarAluno(@PathVariable Long id, @RequestBody @Valid AlunoRequestDto alunoRequestDto){
        AlunoResponseDto aluno = alunoService.atualizarAluno(id, alunoRequestDto);

        return ResponseEntity.ok(aluno);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarAluno(@PathVariable Long id){
        alunoService.deletarAluno(id);

        return ResponseEntity.noContent().build();
    }
}
