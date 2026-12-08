package com.estudos.Academia.controller.treino;



import com.estudos.Academia.dto.treino.TreinoRequestDto;
import com.estudos.Academia.dto.treino.TreinoResponseDto;
import com.estudos.Academia.service.treino.TreinoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/treinos")
@RequiredArgsConstructor
public class TreinoController {

    private final TreinoService treinoService;

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<TreinoResponseDto>> listarTreinos(){
        List<TreinoResponseDto> listaTreinos = treinoService.listarTreinos();

        return ResponseEntity.ok(listaTreinos);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<TreinoResponseDto> buscarTreino(@PathVariable Long id){
        Optional<TreinoResponseDto> treinoId = treinoService.buscarTreinosPorId(id);

        if(treinoId.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(treinoId.get());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<TreinoResponseDto> cadastrarTreino(@RequestBody @Valid TreinoRequestDto treinoRequestDto){
        TreinoResponseDto treino = treinoService.cadastrarTreinos(treinoRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(treino);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<TreinoResponseDto> atualizarTreino(@PathVariable Long id, @RequestBody @Valid TreinoRequestDto treinoRequestDto){
        TreinoResponseDto treino = treinoService.atualizarTreinos(id, treinoRequestDto);

        return ResponseEntity.ok(treino);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTreino(@PathVariable Long id){
        treinoService.deletarTreinos(id);

        return ResponseEntity.noContent().build();
    }
}
