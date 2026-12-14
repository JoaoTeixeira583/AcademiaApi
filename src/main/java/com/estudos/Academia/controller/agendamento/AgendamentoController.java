package com.estudos.Academia.controller.agendamento;

import com.estudos.Academia.dto.agendamento.AgendamentoRequestDto;
import com.estudos.Academia.dto.agendamento.AgendamentoResponseDto;
import com.estudos.Academia.service.agendamento.AgendamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;


    @PostMapping
    @PreAuthorize("hasRole('ALUNO')")
    public ResponseEntity<AgendamentoResponseDto> agendarAluno(@AuthenticationPrincipal UserDetails userDetails,@RequestBody @Valid AgendamentoRequestDto dto){
        AgendamentoResponseDto agendamento = agendamentoService.agendarAluno(userDetails.getUsername(),dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(agendamento);
    }

    @PreAuthorize("hasRole('ALUNO')")
    @GetMapping("/minhas")
    public ResponseEntity<List<AgendamentoResponseDto>> listarAgendamentosAluno(@AuthenticationPrincipal UserDetails userDetails){
        List<AgendamentoResponseDto> listaAgendamento = agendamentoService.listarAgendamentosDoAluno(userDetails.getUsername());

        return ResponseEntity.status(HttpStatus.OK).body(listaAgendamento);
    }

    @PreAuthorize("hasRole('ALUNO')")
    @PostMapping("/{idAgendamento}/cancelar")
    public ResponseEntity<AgendamentoResponseDto> cancelarAgendamento(@AuthenticationPrincipal UserDetails userDetails, @PathVariable Long idAgendamento){
        AgendamentoResponseDto agendamento = agendamentoService.cancelarAgendamento(userDetails.getUsername(), idAgendamento);

        return ResponseEntity.ok(agendamento);
    }
}
