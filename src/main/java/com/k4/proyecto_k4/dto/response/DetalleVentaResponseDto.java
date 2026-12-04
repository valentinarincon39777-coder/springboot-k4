package com.k4.proyecto_k4.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Información del detalle de una venta")
public record DetalleVentaResponseDto(

        @Schema(description = "ID del detalle de venta", example = "1")
        Long id,

        @Schema(description = "Cantidad de productos vendidos", example = "1")
        Integer cantidad,

        @Schema(description = "Subtotal de los productos vendidos", example = "1500")
        BigDecimal subtotal,

        @Schema(description = "Información del producto vendido")
        ProductoDetalleResponseDto producto,

        @Schema(description = "Información de la venta asociada")
        VentasResponseDto venta

) {
}