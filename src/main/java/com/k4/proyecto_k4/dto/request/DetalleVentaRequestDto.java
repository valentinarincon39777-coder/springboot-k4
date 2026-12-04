package com.k4.proyecto_k4.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Schema(description = "Datos para registrar el detalle de una venta")
public record DetalleVentaRequestDto(

        @Schema(description = "Cantidad de productos vendidos", example = "3")
        @NotNull(message="no puede ser un valor nulo")
        @Positive(message="tiene que ser un valor positivo")
        Integer cantidad,

        @Schema(description = "Subtotal de los productos vendidos", example = "45")
        @NotNull(message="no puede ser un valor nulo")
        @Positive(message="tiene que ser un valor positivo")
        BigDecimal subtotal,

        @Schema(description = "ID del producto vendido", example = "1")
        @NotNull(message="no puede ser un valor nulo")
        @Positive(message="tiene que ser un valor positivo")
        Long productoId,

        @Schema(description = "ID de la venta asociada", example = "1")
        @NotNull(message="no puede ser un valor nulo")
        @Positive(message="tiene que ser un valor positivo")
        Long ventaId

) {
}