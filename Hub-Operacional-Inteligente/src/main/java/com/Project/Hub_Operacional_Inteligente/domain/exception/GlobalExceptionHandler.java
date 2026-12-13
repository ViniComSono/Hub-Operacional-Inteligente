package com.Project.Hub_Operacional_Inteligente.domain.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.server.ResponseStatusException;
import java.time.Instant;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<MessageException> handlerFieldValidatorException(ResponseStatusException ex, HttpServletRequest request){
         HttpStatus httpStatus = HttpStatus.resolve(ex.getStatusCode().value());
         String message = ex.getReason() != null ? ex.getReason() : "Requisição inválida.";
         ResponseEntity.BodyBuilder bodyBuilder =
                 (httpStatus != null) ? ResponseEntity.status(httpStatus) : ResponseEntity.status(ex.getStatusCode().value());

        return bodyBuilder.body(MessageException.builder()
                .status(httpStatus)
                .message(message)
                .path(request.getRequestURI())
                .instant(Instant.now())
                .build());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MessageException> handlerMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest request){
        HttpStatus status = HttpStatus.BAD_REQUEST;
        List<FieldException> fields = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> FieldException.builder()
                        .field(error.getField())
                        .rejectedValue(error.getRejectedValue())
                        .message(error.getDefaultMessage())
                        .build()).toList();

        return ResponseEntity.status(status).body(MessageException.builder()
                .status(status)
                .message("Campos inválidos na requisição.")
                .path(request.getRequestURI())
                .instant(Instant.now())
                .fields(fields)
                .build());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageException> handleGlobalException(Exception ex, HttpServletRequest request){
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        return ResponseEntity.status(status).body(MessageException.builder()
                .status(status)
                .message("Ocorreu um erro interno inesperado.")
                .path(request.getContextPath())
                .instant(Instant.now())
                .build());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<MessageException> handleMessageNotReadableException(HttpMessageNotReadableException ex, HttpServletRequest request){
        HttpStatus status = HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(MessageException.builder()
                .status(status)
                .message("Corpo da requisição inválido ou com tipo/valor incompatível (verifique JSON, enums e datas).")
                .path(request.getRequestURI())
                .instant(Instant.now())
                .build());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<MessageException> handleDataIntegrityViolationException(DataIntegrityViolationException ex, HttpServletRequest request){
        HttpStatus status = HttpStatus.CONFLICT;
        return ResponseEntity.status(status).body(MessageException.builder()
                .status(status)
                .message("Conflito de dados ou violação de integridade no banco.")
                .path(request.getContextPath())
                .instant(Instant.now())
                .build());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<MessageException> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex, HttpServletRequest request){
        HttpStatus status = HttpStatus.BAD_REQUEST;
        String argumentName = ex.getName();
        Object refusedValue = ex.getValue();
        String exceptedType = ex.getRequiredType() != null ? ex.getRequiredType().getSimpleName() : "(Tipo não identificado pelo sistema)";

        String message = String.format("O parâmetro '%s' recebeu  o valor '%s', mas era esperado um valor do tipo '%s'",  argumentName, refusedValue, exceptedType);

        return ResponseEntity.status(status).body(MessageException.builder()
                .status(status)
                .message(message)
                .path(request.getRequestURI())
                .instant(Instant.now())
                .build());
    }
}
