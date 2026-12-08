package com.estudos.Academia.controller.plano;


import com.estudos.Academia.dto.plano.PlanoRequestDto;
import com.estudos.Academia.dto.plano.PlanoResponseDto;
import com.estudos.Academia.service.plano.PlanoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/planos")
@RequiredArgsConstructor
public class PlanoController {

    private final PlanoService planoService;

    @GetMapping
    public ResponseEntity<List<PlanoResponseDto>> listarPlanos(){
        List<PlanoResponseDto> listaPlanos = planoService.listarPlano();

        return ResponseEntity.ok(listaPlanos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlanoResponseDto> buscarPlano(@PathVariable Long id){
        Optional<PlanoResponseDto> planoId = planoService.buscarPlanoPorId(id);

        if(planoId.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(planoId.get());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<PlanoResponseDto> cadastrarPlano(@RequestBody @Valid PlanoRequestDto planoRequestDto){
        PlanoResponseDto plano = planoService.cadastrarPlanos(planoRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(plano);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<PlanoResponseDto> atualizarPlano(@PathVariable Long id, @RequestBody @Valid PlanoRequestDto planoRequestDto){
        PlanoResponseDto plano = planoService.atualizarPlano(id, planoRequestDto);

        return ResponseEntity.ok(plano);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPlano(@PathVariable Long id){
        planoService.deletarPlano(id);

        return ResponseEntity.noContent().build();
    }
}
