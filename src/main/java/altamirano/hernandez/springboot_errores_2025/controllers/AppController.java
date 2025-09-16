package altamirano.hernandez.springboot_errores_2025.controllers;

import altamirano.hernandez.springboot_errores_2025.exceptions.AritmeticException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/errors")
public class AppController {
    @GetMapping("/prueba")
    public ResponseEntity<?> prueba() {
        try {
            Map<String, Object> json = new HashMap<>();
            json.put("message", "Funcionando controlador de errores");
            return ResponseEntity.status(HttpStatus.OK).body(json);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping("/aritmetic/exception")
    public ResponseEntity<?> aritmeticException() {
        throw new AritmeticException("Funcionando controlador de errores");
    }
}