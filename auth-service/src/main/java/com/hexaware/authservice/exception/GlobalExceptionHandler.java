package com.hexaware.authservice.exception;

import com.hexaware.authservice.dto.ErrorResponse; 
import org.springframework.http.HttpStatus; 
import org.springframework.http.ResponseEntity; 
import org.springframework.validation.FieldError; 
import org.springframework.web.bind.MethodArgumentNotValidException; 
import org.springframework.web.bind.annotation.RestControllerAdvice; 
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime; 
import java.util.List;

@RestControllerAdvice 
public class GlobalExceptionHandler {

@org.springframework.web.bind.annotation.ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
    List<String> details = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(FieldError::getDefaultMessage)
            .toList();

    ErrorResponse error = new ErrorResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(), "Validation Error", details);
    return ResponseEntity.badRequest().body(error);
}

@org.springframework.web.bind.annotation.ExceptionHandler(ResponseStatusException.class)
public ResponseEntity<ErrorResponse> handleResponseStatus(ResponseStatusException ex) {
    ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            ex.getStatusCode().value(),
            ex.getReason() == null ? "Error" : ex.getReason(),
            List.of(ex.getReason() == null ? "Request failed" : ex.getReason())
    );
    return ResponseEntity.status(ex.getStatusCode()).body(error);
}

@org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
    ErrorResponse error = new ErrorResponse(
            LocalDateTime.now(),
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "Internal Server Error",
            List.of(ex.getMessage() == null ? "Unexpected error" : ex.getMessage())
    );
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
}
}