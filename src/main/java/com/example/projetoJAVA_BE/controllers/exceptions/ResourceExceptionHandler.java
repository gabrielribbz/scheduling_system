package com.example.projetoJAVA_BE.controllers.exceptions;

import com.example.projetoJAVA_BE.services.exceptions.DataIntegrityViolationException;
import com.example.projetoJAVA_BE.services.exceptions.ObjectNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe global que intercepta exceções lançadas por qualquer @RestController.
 * Ela usa a anotação @ControllerAdvice.
 */
@ControllerAdvice
public class ResourceExceptionHandler {

    /**
     * Manipulador para a exceção ObjectNotFoundException.
     * Retorna um status 404 (NOT_FOUND).
     */
    @ExceptionHandler(ObjectNotFoundException.class)
    public ResponseEntity<StandardError> objectNotFound(ObjectNotFoundException ex, HttpServletRequest request) {
        StandardError error = new StandardError(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                "Não Encontrado",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    /**
     * Manipulador para a exceção DataIntegrityViolationException.
     * Retorna um status 400 (BAD_REQUEST).
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<StandardError> dataIntegrityViolation(DataIntegrityViolationException ex, HttpServletRequest request) {
        StandardError error = new StandardError(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Violação de Dados",
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    /**
     * Manipulador para exceções de validação (@Valid).
     * Retorna um status 400 (BAD_REQUEST) com uma lista de erros.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<StandardError> validationError(MethodArgumentNotValidException ex, HttpServletRequest request) {
        ValidationError error = new ValidationError(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Erro de Validação",
                "Erro na validação dos campos",
                request.getRequestURI()
        );

        // Pega todos os erros de campo (ex: "O campo NOME é obrigatório")
        for(FieldError x : ex.getBindingResult().getFieldErrors()) {
            error.addError(x.getField(), x.getDefaultMessage());
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}

/**
 * Classe auxiliar para a resposta de erro padrão.
 * VAI NO MESMO ARQUIVO!
 */
class StandardError {
    protected LocalDateTime timestamp;
    protected Integer status;
    protected String error;
    protected String message;
    protected String path;

    public StandardError() { super(); }
    public StandardError(LocalDateTime timestamp, Integer status, String error, String message, String path) {
        super();
        this.timestamp = timestamp;
        this.status = status;
        this.error = error;
        this.message = message;
        this.path = path;
    }

    // Getters e Setters
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }
}

/**
 * Classe auxiliar para erros de validaeção (contém uma lista de erros).
 * VAI NO MESMO ARQUIVO!
 */
class ValidationError extends StandardError {
    private List<FieldMessage> errors = new ArrayList<>();

    public ValidationError() { super(); }
    public ValidationError(LocalDateTime timestamp, Integer status, String error, String message, String path) {
        super(timestamp, status, error, message, path);
    }

    public List<FieldMessage> getErrors() { return errors; }
    public void addError(String fieldName, String message) {
        this.errors.add(new FieldMessage(fieldName, message));
    }
}

/**
 * Classe auxiliar para a mensagem de erro de um campo específico.
 * VAI NO MESMO ARQUIVO!
 */
class FieldMessage {
    private String fieldName;
    private String message;

    public FieldMessage() { super(); }
    public FieldMessage(String fieldName, String message) {
        super();
        this.fieldName = fieldName;
        this.message = message;
    }

    // Getters e Setters
    public String getFieldName() { return fieldName; }
    public void setFieldName(String fieldName) { this.fieldName = fieldName; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}