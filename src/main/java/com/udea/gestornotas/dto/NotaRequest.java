package com.udea.gestornotas.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record NotaRequest(

        @NotBlank
        String cedula,

        @NotBlank
        String codigoMateria,

        @NotBlank
        String periodo,

        String descripcion,

        @NotNull
        @DecimalMin("0.0")
        @DecimalMax("5.0")
        @Digits(integer = 1, fraction = 1)
        BigDecimal valor

) {}