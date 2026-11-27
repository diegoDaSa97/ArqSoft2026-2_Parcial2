package com.udea.gestornotas.dto;

import java.util.List;

public record EstudianteNotasResponse(
        String cedula,
        String nombres,
        String apellidos,
        List<NotaResponse> notas
) {}