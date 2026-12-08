package com.estudos.Academia.controller.exercicio;


import com.estudos.Academia.dto.exercicio.ExercicioRequestDto;
import com.estudos.Academia.dto.exercicio.ExercicioResponseDto;
import com.estudos.Academia.service.exercicio.ExercicioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/exercicios")
@RequiredArgsConstructor
public class ExercicioController {

    private final ExercicioService exercicioService;

    @GetMapping
    public ResponseEntity<List<ExercicioResponseDto>> listarExercicios(){
        List<ExercicioResponseDto> listaExercicios = exercicioService.listarExercicios();

        return ResponseEntity.ok(listaExercicios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExercicioResponseDto> buscarExercicio(@PathVariable Long id){
        Optional<ExercicioResponseDto> exercicioId = exercicioService.buscarExerciciosPorId(id);

        if(exercicioId.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(exercicioId.get());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ExercicioResponseDto> cadastrarExercicio(@RequestBody @Valid ExercicioRequestDto exercicioRequestDto){
        ExercicioResponseDto exercicio = exercicioService.cadastrarExercicio(exercicioRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(exercicio);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<ExercicioResponseDto> atualizarExercicio(@PathVariable Long id, @RequestBody @Valid ExercicioRequestDto exercicioRequestDto){
        ExercicioResponseDto exercicio = exercicioService.atualizarExercicios(id, exercicioRequestDto);

        return ResponseEntity.ok(exercicio);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarExercicio(@PathVariable Long id){
        exercicioService.deletarExercicio(id);

        return ResponseEntity.noContent().build();
    }
}
