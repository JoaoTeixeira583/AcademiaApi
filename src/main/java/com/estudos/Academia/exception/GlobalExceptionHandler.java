package com.estudos.Academia.exception;


import com.estudos.Academia.dto.ApiErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiErrorResponse> tratarErroGenerico( HttpServletRequest request){
         ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
                 .dataHorarioErro(LocalDateTime.now())
                 .status(500)
                 .erro("Internal Server Error")
                 .mensagem("Ocorreu um erro interno no servidor.")
                 // para qual rota da api deu erro
                 .path(request.getRequestURI())
                 .build();

         return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiErrorResponse);
    }
}
