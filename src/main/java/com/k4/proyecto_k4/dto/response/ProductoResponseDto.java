package com.k4.proyecto_k4.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;

@Schema(description = "Información del producto")
public record ProductoResponseDto(

        @Schema(description = "ID del producto", example = "1")
        Long id,

        @Schema(description = "Nombre del producto", example = "Laptop Gamer")
        String nombre,

        @Schema(description = "Marca del producto", example = "Asus")
        String marca,

        @Schema(description = "Precio de compra", example = "470")
        BigDecimal precioCompra,

        @Schema(description = "Precio de venta", example = "1500")
        BigDecimal precioVenta,

        @Schema(description = "Stock disponible", example = "100")
        Integer stock

) {
}