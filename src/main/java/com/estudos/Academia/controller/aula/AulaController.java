package com.estudos.Academia.controller.aula;


import com.estudos.Academia.dto.aula.AulaRequestDto;
import com.estudos.Academia.dto.aula.AulaResponseDto;
import com.estudos.Academia.service.aula.AulaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/aulas")
@RequiredArgsConstructor
public class AulaController {

    private final AulaService aulaService;

    @GetMapping
    public ResponseEntity<List<AulaResponseDto>> listaAula(){
        List<AulaResponseDto> listaAula = aulaService.listarProximasAulas();

        return ResponseEntity.ok(listaAula);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AulaResponseDto> buscarAulaPorId(@PathVariable Long id){
        Optional<AulaResponseDto> aula = aulaService.buscarPorId(id);

        if(aula.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(aula.get());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<AulaResponseDto> criarAula(@RequestBody @Valid AulaRequestDto aulaRequestDto){
        AulaResponseDto aula = aulaService.criarAula(aulaRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(aula);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<AulaResponseDto> atualizarAula(@PathVariable Long id, @RequestBody @Valid  AulaRequestDto aulaRequestDto){
        AulaResponseDto aulaAtualizado = aulaService.atualizarAula(id, aulaRequestDto);

        return ResponseEntity.ok(aulaAtualizado);
    }

}
