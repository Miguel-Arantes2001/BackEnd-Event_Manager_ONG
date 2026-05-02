package com.ong.voluntarios.exception;

import com.ong.voluntarios.exception.ExcecoesDeNegocio.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Tratamento centralizado de exceções.
 *
 * Intercepta exceções lançadas pelos Services e Controllers
 * e retorna respostas HTTP padronizadas e amigáveis.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // ----- Erros de negócio -----

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> handleNaoEncontrado(RecursoNaoEncontradoException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErroResponse(404, ex.getMessage()));
    }

    @ExceptionHandler(TurnoSemVagasException.class)
    public ResponseEntity<ErroResponse> handleSemVagas(TurnoSemVagasException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErroResponse(409, ex.getMessage()));
    }

    @ExceptionHandler(InscricaoDuplicadaException.class)
    public ResponseEntity<ErroResponse> handleDuplicada(InscricaoDuplicadaException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErroResponse(409, ex.getMessage()));
    }

    // ----- Erros de validação (@Valid) -----

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroValidacaoResponse> handleValidacao(MethodArgumentNotValidException ex) {
        Map<String, String> erros = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String campo = ((FieldError) error).getField();
            String mensagem = error.getDefaultMessage();
            erros.put(campo, mensagem);
        });

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErroValidacaoResponse(400, "Dados inválidos", erros));
    }

    // ----- Erros inesperados -----

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleGenerico(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErroResponse(500, "Ocorreu um erro inesperado. Tente novamente."));
    }

    // ----- Classes de resposta de erro -----

    public record ErroResponse(int status, String mensagem) {
        public LocalDateTime timestamp() { return LocalDateTime.now(); }
    }

    public record ErroValidacaoResponse(int status, String mensagem, Map<String, String> erros) {
        public LocalDateTime timestamp() { return LocalDateTime.now(); }
    }
}