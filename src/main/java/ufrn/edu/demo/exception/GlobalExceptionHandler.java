package ufrn.edu.demo.exception;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;
import ufrn.edu.demo.dto.response.ErroResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(EntityNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErroResponseDTO tratarNaoEncontrado(EntityNotFoundException ex) {
        return new ErroResponseDTO(
                LocalDateTime.now(),
                404,
                "Recurso não encontrado",
                List.of(ex.getMessage())
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponseDTO tratarValidacao(MethodArgumentNotValidException ex) {
        List<String> mensagens = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .toList();

        return new ErroResponseDTO(
                LocalDateTime.now(),
                400,
                "Erro de validação",
                mensagens
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponseDTO tratarJsonInvalido(HttpMessageNotReadableException ex) {
        return new ErroResponseDTO(
                LocalDateTime.now(),
                400,
                "Erro de validação",
                List.of("Corpo da requisição ausente ou JSON inválido")
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErroResponseDTO tratarParametroFaltando(MissingServletRequestParameterException ex) {
        return new ErroResponseDTO(
                LocalDateTime.now(),
                400,
                "Erro de validação",
                List.of(ex.getMessage())
        );
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    @ResponseStatus(HttpStatus.METHOD_NOT_ALLOWED)
    public ErroResponseDTO tratarMetodoNaoSuportado(HttpRequestMethodNotSupportedException ex) {
        return new ErroResponseDTO(
                LocalDateTime.now(),
                405,
                "Método não suportado",
                List.of(ex.getMessage())
        );
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ErroResponseDTO tratarErroGeral(Exception ex) {
        log.error("Erro interno não tratado", ex);
        return new ErroResponseDTO(
                LocalDateTime.now(),
                500,
                "Erro interno",
                List.of("Ocorreu um erro inesperado")
        );
    }
}