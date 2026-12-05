package com.estudos.Academia.controller.avaliacaofisica;

import com.estudos.Academia.dto.avaliacaofisica.AvaliacaoFisicaRequestDto;
import com.estudos.Academia.dto.avaliacaofisica.AvaliacaoFisicaResponseDto;
import com.estudos.Academia.service.avaliacaofisica.AvaliacaoFisicaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/alunos/{idAluno}/avaliacoes")
public class AvaliacaoFisicaController {

    private final AvaliacaoFisicaService avaliacaoFisicaService;

    @GetMapping
    public ResponseEntity<List<AvaliacaoFisicaResponseDto>> listarAvaliacoesDoAluno(@PathVariable Long idAluno){
        List<AvaliacaoFisicaResponseDto> listaAvaliacao = avaliacaoFisicaService.listarAvaliacoesDoAluno(idAluno);

        return ResponseEntity.ok().body(listaAvaliacao);
    }

    @PostMapping
    public ResponseEntity<AvaliacaoFisicaResponseDto> criarAvaliacao(@PathVariable Long idAluno,@RequestBody @Valid AvaliacaoFisicaRequestDto dto){
        AvaliacaoFisicaResponseDto avaliacaoFisica = avaliacaoFisicaService.registrarAvaliacao(idAluno, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(avaliacaoFisica);
    }
}
