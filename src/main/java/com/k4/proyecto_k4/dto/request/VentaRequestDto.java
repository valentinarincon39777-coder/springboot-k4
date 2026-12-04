package com.k4.proyecto_k4.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Schema(description = "Datos para registrar una venta")
public record VentaRequestDto(

        @Schema(description = "Monto total de la venta", example = "150")
        @NotNull(message="no puede ser un valor nulo")
        @Positive(message="tiene que ser un valor positivo")
        BigDecimal total,

        @Schema(description = "Identificador del cliente", example = "1")
        @NotNull(message="no puede ser un valor nulo")
        @Positive(message="tiene que ser un valor positivo")
        Long cliente,

        @Schema(description = "Vuelto entregado al cliente", example = "10")
        @Positive(message="tiene que ser un valor positivo")
        BigDecimal vueltos

) {
}