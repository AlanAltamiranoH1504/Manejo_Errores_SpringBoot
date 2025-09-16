package altamirano.hernandez.springboot_errores_2025.controllers;

import altamirano.hernandez.springboot_errores_2025.exceptions.AritmeticException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ErrorController {

    @ExceptionHandler(AritmeticException.class)
    public ResponseEntity<?> handleAritmeticError(AritmeticException ex) {
        Map<String, Object> json = new HashMap<>();
        json.put("error", ex.getMessage());
        return new ResponseEntity<>(json, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
