package com.estudos.Academia.controller.matricula;



import com.estudos.Academia.dto.matricula.MatriculaRequestDto;
import com.estudos.Academia.dto.matricula.MatriculaResponseDto;
import com.estudos.Academia.service.matricula.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/matriculas")
@RequiredArgsConstructor
public class MatriculaController {

    private final MatriculaService matriculaService;

    @GetMapping
    public ResponseEntity<List<MatriculaResponseDto>> listarMatriculas(){
        List<MatriculaResponseDto> listaMatriculas = matriculaService.listarMatricula();

        return ResponseEntity.ok(listaMatriculas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MatriculaResponseDto> buscarMatricula(@PathVariable Long id){
        Optional<MatriculaResponseDto> matriculaId = matriculaService.buscarMatriculaPorId(id);

        if(matriculaId.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(matriculaId.get());
    }

    @PostMapping
    public ResponseEntity<MatriculaResponseDto> cadastrarMatricula(@RequestBody @Valid MatriculaRequestDto matriculaRequestDto){
        MatriculaResponseDto matricula = matriculaService.cadastrarMatricula(matriculaRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(matricula);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MatriculaResponseDto> atualizarMatricula(@PathVariable Long id, @RequestBody @Valid MatriculaRequestDto matriculaRequestDto){
        MatriculaResponseDto matricula = matriculaService.atualizarMatricula(id, matriculaRequestDto);

        return ResponseEntity.ok(matricula);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarMatricula(@PathVariable Long id){
        matriculaService.deletarMatricula(id);

        return ResponseEntity.noContent().build();
    }
}
