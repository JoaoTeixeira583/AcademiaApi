package com.estudos.Academia.exception;

import com.estudos.Academia.dto.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import org.springframework.security.access.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> tratarErroGenerico(Exception ex,HttpServletRequest request){
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .dataHorarioErro(LocalDateTime.now())
                .status(500)
                .erro("Internal Server Error")
                .mensagem("Ocorreu um erro interno no servidor")
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiErrorResponse);
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ApiErrorResponse> tratarRecursoNaoEncontrado( RecursoNaoEncontradoException ex,HttpServletRequest request){
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .dataHorarioErro(LocalDateTime.now())
                .status(404)
                .erro("Recurso não encontrado")
                .mensagem(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(apiErrorResponse);
    }

    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ApiErrorResponse> tratarRegraNegocio( RegraNegocioException ex,HttpServletRequest request){
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .dataHorarioErro(LocalDateTime.now())
                .status(409)
                .erro("Conflict")
                .mensagem(ex.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.CONFLICT).body(apiErrorResponse);
    }

    // JSON malformado, data em formato errado ou tipo incompatível no corpo da requisição
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiErrorResponse> tratarCorpoInvalido(HttpMessageNotReadableException ex,HttpServletRequest request){
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .dataHorarioErro(LocalDateTime.now())
                .status(400)
                .erro("Bad Request")
                .mensagem("Corpo da requisição inválido ou malformado")
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiErrorResponse);
    }

    // parâmetro da URL com tipo errado, ex: /alunos/abc
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiErrorResponse> tratarParametroInvalido(MethodArgumentTypeMismatchException ex,HttpServletRequest request){
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .dataHorarioErro(LocalDateTime.now())
                .status(400)
                .erro("Bad Request")
                .mensagem("O parâmetro '" + ex.getName() + "' possui um valor inválido")
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiErrorResponse);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> tratarErroValidacao(MethodArgumentNotValidException ex,HttpServletRequest request){
        String mensagem = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .collect(Collectors.joining("; "));

        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .dataHorarioErro(LocalDateTime.now())
                .status(400)
                .erro("Bad Request")
                .mensagem(mensagem)
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiErrorResponse);
    }

    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiErrorResponse> tratarUsuarioInvalido(BadCredentialsException ex,HttpServletRequest request){
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .dataHorarioErro(LocalDateTime.now())
                .status(401)
                .erro("Unauthorized")
                .mensagem("E-mail ou senha inválidos")
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(apiErrorResponse);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiErrorResponse> tratarAcessoNegado(
            AccessDeniedException ex,HttpServletRequest request
    ){
        ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                .dataHorarioErro(LocalDateTime.now())
                .status(403)
                .erro("Forbidden")
                .mensagem("Você não tem permissão para acessar este recurso")
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(apiErrorResponse);
    }
}