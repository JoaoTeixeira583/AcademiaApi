
package com.estudos.Academia.controller.pagamento;

import com.estudos.Academia.dto.pagamento.PagamentoRequestDto;
import com.estudos.Academia.dto.pagamento.PagamentoResponseDTO;
import com.estudos.Academia.service.pagamento.PagamentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/matriculas/{matriculaId}/pagamentos")
@RequiredArgsConstructor
public class PagamentoController {

    private final PagamentoService pagamentoService;

    @GetMapping
    public ResponseEntity<List<PagamentoResponseDTO>> listarPagamentosDaMatricula(
            @PathVariable Long matriculaId
    ) {
        return ResponseEntity.ok(pagamentoService.listarPagamentosDaMatricula(matriculaId));
    }

    @PostMapping
    public ResponseEntity<PagamentoResponseDTO> criarPagamento(
            @PathVariable Long matriculaId,
            @RequestBody @Valid PagamentoRequestDto dto
    ) {
        PagamentoResponseDTO pagamento = pagamentoService.criarPagamento(dto,matriculaId);

        return ResponseEntity.status(HttpStatus.CREATED).body(pagamento);
    }

    @PostMapping("/{pagamentoId}/pagar")
    public ResponseEntity<PagamentoResponseDTO> marcarPagamentoPago(@PathVariable Long pagamentoId,@PathVariable Long matriculaId){
        PagamentoResponseDTO pagamento = pagamentoService.marcarPagamentoComoPago(pagamentoId,matriculaId);

        return ResponseEntity.ok(pagamento);
    }
}