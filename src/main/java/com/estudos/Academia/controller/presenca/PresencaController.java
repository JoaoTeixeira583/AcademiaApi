package com.estudos.Academia.controller.presenca;

import com.estudos.Academia.dto.presenca.PresencaRequestDto;
import com.estudos.Academia.dto.presenca.PresencaResponseDto;
import com.estudos.Academia.service.presenca.PresencaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/presencas")
@RequiredArgsConstructor
public class PresencaController {

    private final PresencaService presencaService;

    @PostMapping
    public ResponseEntity<PresencaResponseDto> registrarCheckin(@RequestBody @Valid PresencaRequestDto presencaRequestDto){
        PresencaResponseDto presenca = presencaService.registrarCheckin(presencaRequestDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(presenca);
    }

    @GetMapping("/alunos/{idAluno}/presencas")
    public ResponseEntity<List<PresencaResponseDto>> listarPresencas(@PathVariable Long idAluno){
        List<PresencaResponseDto> listaPresenca = presencaService.listarPresencasDoAluno(idAluno);

        return ResponseEntity.ok(listaPresenca);
    }
}
