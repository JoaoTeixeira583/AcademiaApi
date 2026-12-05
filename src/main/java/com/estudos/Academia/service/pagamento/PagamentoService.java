package com.estudos.Academia.service.pagamento;

import com.estudos.Academia.database.model.matricula.Matricula;
import com.estudos.Academia.database.model.pagamento.Pagamento;
import com.estudos.Academia.database.repository.matricula.MatriculaRepository;
import com.estudos.Academia.database.repository.pagamento.PagamentoRepository;
import com.estudos.Academia.dto.pagamento.PagamentoRequestDto;
import com.estudos.Academia.dto.pagamento.PagamentoResponseDTO;
import com.estudos.Academia.enums.pagamento.StatusPagamento;
import com.estudos.Academia.exception.RecursoNaoEncontradoException;
import com.estudos.Academia.exception.RegraNegocioException;
import com.estudos.Academia.mapper.pagamento.PagamentoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;



@Service
@RequiredArgsConstructor
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;
    private final PagamentoMapper pagamentoMapper;
    private final MatriculaRepository matriculaRepository;

    public PagamentoResponseDTO criarPagamento(PagamentoRequestDto dto,Long matriculaId){

        Matricula matricula = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar matricula"));

        Pagamento pagamento = pagamentoRepository.save(pagamentoMapper.toEntity(dto,matricula));

        return pagamentoMapper.toDto(pagamento);
    }

    public List<PagamentoResponseDTO> listarPagamentosDaMatricula(Long matriculaId){

        Matricula matricula = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar matricula"));

        List<Pagamento> listaPagamentos = pagamentoRepository.findByMatricula_IdOrderByDataVencimentoDesc(matriculaId);

        return listaPagamentos.stream()
                .map(pagamento -> pagamentoMapper.toDto(pagamento))
                .toList();
    }

    public PagamentoResponseDTO marcarPagamentoComoPago(Long idPagamento,Long idMatricula){
        Pagamento pagamento = pagamentoRepository.findById(idPagamento)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar pagamento"));

        Matricula matricula = matriculaRepository.findById(idMatricula)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Erro ao encontrar matricula"));

        // para ver se o id do objeto pagamento e igual ao id da matricula
        if (pagamento.getMatricula() == null
                || !pagamento.getMatricula().getId().equals(matricula.getId())) {
            throw new RegraNegocioException("O pagamento não pertence a essa matrícula");
        }

        validarPagamentoPendente(pagamento);

        pagamento.setStatus(StatusPagamento.PAGO);
        pagamento.setDataPagamento(LocalDateTime.now());

        pagamentoRepository.save(pagamento);
        PagamentoResponseDTO pagamentoResponseDTO = pagamentoMapper.toDto(pagamento);

        return pagamentoResponseDTO;
    }

    public void validarPagamentoPendente(Pagamento pagamento){
        if(pagamento.getStatus() == StatusPagamento.PAGO){
            throw new RegraNegocioException("Este pagamento já foi realizado.");
        }
    }
}