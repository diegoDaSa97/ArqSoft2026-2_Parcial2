package com.udea.gestornotas.dto;

import java.math.BigDecimal;

public record NotaResponse(
        String materia,
        String codigoMateria,
        String periodo,
        String descripcion,
        BigDecimal valor
) {}