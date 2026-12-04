package com.k4.proyecto_k4.dto.request;




//Armo el body o cuerpo de la solicitud tipo request
//con la finalidad de que, sea cual sea el frmato que se escoja(xml,text,json),
//sigan siempre los parametros o argumentos establecidos


//Información que esperamos recibir del usuario.

//Un record es un tipo especial de clase de Java diseñado principalmente para almacenar y transportar datos.
//Los records son especialmente útiles para los DTOs porque normalmente solo necesitamos transportar información, no modificarla constantemente.
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Schema(description = "datos para crear el producto")
public record ProductoRequestDto(

        //Esta clase tiene dos responsabilidades principales: establecer la estructura de los datos de entrada y definir las restricciones que deben cumplir esos datos.
        @Schema(description="Nombre del producto", example="Laptop Gamer")
        @NotBlank
        @Size(max = 50)
        String nombre,


        @Schema(description = "Marca del producto", example = "Asus")
        @NotBlank
        @Size(max = 50)
        String marca,


        @Schema(description = "Precio de compra", example = "470")
        @NotNull
        @Positive
        BigDecimal precioCompra,


        @Schema(description = "Precio de venta", example = "1500")
        @NotNull
        @Positive
        BigDecimal precioVenta,



        @Schema(description = "Stock del producto", example = "100")
        //	Restringe la cantidad de dígitos enteros y decimales.
        @Digits(integer=5, fraction=0, message="no se aceptan stock de mas de 5 digitos")
        @Max(value = 99999, message = "no se aceptan stock de mas de 5 digitos")
        @NotNull(message="El stock no puede ser nulo")
        @PositiveOrZero(message="El stock debe ser positivo o cero")
        Integer stock


        ) {



}
