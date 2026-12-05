package com.estudos.Academia.controller.agendamento;

import com.estudos.Academia.dto.agendamento.AgendamentoRequestDto;
import com.estudos.Academia.dto.agendamento.AgendamentoResponseDto;
import com.estudos.Academia.service.agendamento.AgendamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos/{idAluno}/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;


    @PostMapping
    public ResponseEntity<AgendamentoResponseDto> agendarAluno(@PathVariable Long idAluno, @RequestBody @Valid AgendamentoRequestDto dto){
        AgendamentoResponseDto agendamento = agendamentoService.agendarAluno(idAluno, dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(agendamento);
    }

    @GetMapping
    public ResponseEntity<List<AgendamentoResponseDto>> listarAgendamentosAluno(@PathVariable Long idAluno){
        List<AgendamentoResponseDto> listaAgendamento = agendamentoService.listarAgendamentosDoAluno(idAluno);

        return ResponseEntity.status(HttpStatus.OK).body(listaAgendamento);
    }

    @PostMapping("/{idAgendamento}/cancelar")
    public ResponseEntity<AgendamentoResponseDto> cancelarAgendamento(@PathVariable Long idAluno, @PathVariable Long idAgendamento){
        AgendamentoResponseDto agendamento = agendamentoService.cancelarAgendamento(idAluno, idAgendamento);

        return ResponseEntity.ok(agendamento);
    }
}
