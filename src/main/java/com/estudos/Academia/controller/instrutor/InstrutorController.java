package com.estudos.Academia.controller.instrutor;


import com.estudos.Academia.dto.instrutor.InstrutorRequestDto;
import com.estudos.Academia.dto.instrutor.InstrutorResponseDto;
import com.estudos.Academia.service.instrutor.InstrutorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/instrutores")
@RequiredArgsConstructor
public class InstrutorController {

    private final InstrutorService instrutorService;

    @GetMapping
    public ResponseEntity<List<InstrutorResponseDto>> listarInstrutores() {
        List<InstrutorResponseDto> listaInstrutor = instrutorService.listarInstrutor();

        return ResponseEntity.ok(listaInstrutor);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InstrutorResponseDto> buscarInstrutor(@PathVariable Long id){
        Optional<InstrutorResponseDto> instrutorId = instrutorService.buscarInstrutorPorId(id);

        if(instrutorId.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(instrutorId.get());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<InstrutorResponseDto> cadastrarInstrutor(@RequestBody @Valid InstrutorRequestDto instrutorRequestDto){
        InstrutorResponseDto instrutor = instrutorService.cadastrarInstrutor(instrutorRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(instrutor);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<InstrutorResponseDto> atualizarInstrutor(@PathVariable Long id, @RequestBody @Valid InstrutorRequestDto instrutorRequestDto){
        InstrutorResponseDto instrutor = instrutorService.atualizarInstrutor(id, instrutorRequestDto);

        return ResponseEntity.ok(instrutor);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarInstrutor(@PathVariable Long id){
        instrutorService.deletarInstrutor(id);

        return ResponseEntity.noContent().build();
    }
}
