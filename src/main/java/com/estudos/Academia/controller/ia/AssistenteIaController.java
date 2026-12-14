package com.estudos.Academia.controller.ia;

import com.estudos.Academia.dto.ia.PerguntaIaRequestDto;
import com.estudos.Academia.dto.ia.RespostaIaResponseDto;
import com.estudos.Academia.service.ia.AssistenteIaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ia")
@RequiredArgsConstructor
public class AssistenteIaController {

    private final AssistenteIaService assistenteIaService;

    @PostMapping("/perguntar")
    public ResponseEntity<RespostaIaResponseDto> responderDuvida(@RequestBody @Valid PerguntaIaRequestDto dto){
        String resposta = assistenteIaService.responderDuvida(dto.getPergunta());

        return ResponseEntity.ok(new RespostaIaResponseDto(resposta));
    }
}
