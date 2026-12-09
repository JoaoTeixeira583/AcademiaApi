package com.estudos.Academia.controller.aula;


import com.estudos.Academia.dto.aula.AulaInstrutorRequestDto;
import com.estudos.Academia.dto.aula.AulaRequestDto;
import com.estudos.Academia.dto.aula.AulaResponseDto;
import com.estudos.Academia.service.aula.AulaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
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
    public ResponseEntity<AulaResponseDto> criarAula(@RequestBody @Valid AulaRequestDto dto){
        AulaResponseDto aula = aulaService.criarAula(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(aula);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<AulaResponseDto> atualizarAula(@PathVariable Long id, @RequestBody @Valid AulaRequestDto dto){
        AulaResponseDto aulaAtualizada = aulaService.atualizarAula(id, dto);

        return ResponseEntity.ok(aulaAtualizada);
    }

    @PreAuthorize("hasRole('INSTRUTOR')")
    @PostMapping("/minhas")
    public ResponseEntity<AulaResponseDto> criarAulaInstrutor(@RequestBody @Valid AulaInstrutorRequestDto dto,@AuthenticationPrincipal UserDetails userDetails){
        AulaResponseDto aula = aulaService.criarAulaDoInstrutor(userDetails.getUsername(), dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(aula);
    }

    @PreAuthorize("hasRole('INSTRUTOR')")
    @PutMapping("/minhas/{id}")
    public ResponseEntity<AulaResponseDto> atualizarAulaInstrutor(@PathVariable Long id, @RequestBody @Valid AulaInstrutorRequestDto dto, @AuthenticationPrincipal UserDetails userDetails){
        AulaResponseDto aulaAtualizado = aulaService.atualizarAulaDoInstrutor(id,dto, userDetails.getUsername());

        return ResponseEntity.ok(aulaAtualizado);
    }
}
