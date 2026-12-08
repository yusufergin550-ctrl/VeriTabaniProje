package com.otel.otel_rezervasyon.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CakismaException.class)
    public ResponseEntity<Map<String, String>> cakisma(CakismaException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("hata", e.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> gecersiz(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("hata", e.getMessage()));
    }
}
