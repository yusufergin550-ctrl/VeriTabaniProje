package com.otel.otel_rezervasyon.exception;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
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

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> dogrulamaHatasi(
            MethodArgumentNotValidException e) {
        Map<String, String> alanlar = new LinkedHashMap<>();
        e.getBindingResult().getFieldErrors()
                .forEach(err -> alanlar.put(err.getField(), err.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("hata", "Dogrulama hatasi", "alanlar", alanlar));
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<Map<String, String>> veritabaniHatasi(DataAccessException e) {
        Throwable kok = e;
        while (kok.getCause() != null) {
            kok = kok.getCause();
        }
        String mesaj = kok.getMessage() != null
                ? kok.getMessage()
                : "Veritabani islemi basarisiz";
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("hata", mesaj));
    }
}
