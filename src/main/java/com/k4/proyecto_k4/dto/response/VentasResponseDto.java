package com.k4.proyecto_k4.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Información de la venta")
public record VentasResponseDto(

        @Schema(description = "ID de la venta", example = "1")
        Long id,

        @Schema(description = "Monto total de la venta", example = "1500")
        BigDecimal total,

        @Schema(description = "ID del cliente", example = "5")
        Long cliente,

        @Schema(description = "Vuelto entregado al cliente", example = "20")
        BigDecimal vueltos

) {
}