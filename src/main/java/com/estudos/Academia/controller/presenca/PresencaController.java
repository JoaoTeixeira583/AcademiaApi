package com.estudos.Academia.controller.presenca;


import com.estudos.Academia.database.model.presenca.Presenca;
import com.estudos.Academia.dto.presenca.PresencaRequestDto;
import com.estudos.Academia.dto.presenca.PresencaResponseDto;
import com.estudos.Academia.service.presenca.PresencaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/presencas")
@RequiredArgsConstructor
public class PresencaController {

    private final PresencaService presencaService;

    @PreAuthorize("hasRole('ALUNO')")
    @PostMapping
    public ResponseEntity<PresencaResponseDto> registrarCheckin(@AuthenticationPrincipal UserDetails userDetails){
        PresencaResponseDto presenca = presencaService.registrarCheckin(userDetails.getUsername());

        return ResponseEntity.status(HttpStatus.CREATED).body(presenca);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/alunos/{idAluno}/presencas")
    public ResponseEntity<List<PresencaResponseDto>> listarPresencas(@PathVariable Long idAluno){
        List<PresencaResponseDto> listaPresenca = presencaService.listarPresencasDoAluno(idAluno);

        return ResponseEntity.ok(listaPresenca);
    }

    @PreAuthorize("hasRole('ALUNO')")
    @GetMapping("/minhas")
    public ResponseEntity<List<PresencaResponseDto>> listarPresencasMinhas(@AuthenticationPrincipal UserDetails userDetails){
        List<PresencaResponseDto> listaPresenca= presencaService.listarMinhasPresencas(userDetails.getUsername());

        return ResponseEntity.ok(listaPresenca);
    }
}
