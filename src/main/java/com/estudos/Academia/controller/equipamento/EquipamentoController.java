package com.estudos.Academia.controller.equipamento;


import com.estudos.Academia.dto.equipamento.EquipamentoRequestDto;
import com.estudos.Academia.dto.equipamento.EquipamentoResponseDto;
import com.estudos.Academia.service.equipamento.EquipamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/equipamentos")
@RequiredArgsConstructor
public class EquipamentoController {

    private final EquipamentoService equipamentoService;

    @GetMapping
    public ResponseEntity<List<EquipamentoResponseDto>> listarEquipamentos() {
        List<EquipamentoResponseDto> listaEquipamentos = equipamentoService.listarEquipamentos();

        return ResponseEntity.ok(listaEquipamentos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipamentoResponseDto> buscarEquipamento(@PathVariable Long id){
        Optional<EquipamentoResponseDto> equipamentoId = equipamentoService.buscarEquipamentoPorId(id);

        if(equipamentoId.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(equipamentoId.get());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<EquipamentoResponseDto> cadastrarEquipamento(@RequestBody @Valid EquipamentoRequestDto equipamentoRequestDto){
        EquipamentoResponseDto equipamento = equipamentoService.cadastrarEquipamento(equipamentoRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(equipamento);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<EquipamentoResponseDto> atualizarEquipamento(@PathVariable Long id, @RequestBody @Valid EquipamentoRequestDto equipamentoRequestDto){
        EquipamentoResponseDto equipamento = equipamentoService.atualizarEquipamento(id, equipamentoRequestDto);

        return ResponseEntity.ok(equipamento);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarEquipamento(@PathVariable Long id){
        equipamentoService.deletarEquipamento(id);

        return ResponseEntity.noContent().build();
    }
}
