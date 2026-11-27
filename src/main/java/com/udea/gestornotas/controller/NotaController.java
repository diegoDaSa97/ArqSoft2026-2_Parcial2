package com.udea.gestornotas.controller;

import com.udea.gestornotas.dto.*;
import com.udea.gestornotas.service.NotaService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class NotaController {

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    // CONSULTAR NOTAS POR CEDULA
    @GetMapping("/estudiantes/{cedula}/notas")
    public ResponseEntity<EstudianteNotasResponse> consultarNotas(
            @PathVariable String cedula) {

        return ResponseEntity.ok(
                notaService.consultarNotas(cedula)
        );
    }

    // REGISTRAR UNA NOTA
    @PostMapping("/notas")
    public ResponseEntity<NotaResponse> registrarNota(
            @Valid @RequestBody NotaRequest request) {

        NotaResponse respuesta = notaService.registrarNota(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(respuesta);
    }
}