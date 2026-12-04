package com.k4.proyecto_k4.auth;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Credenciales para iniciar sesión")
public record LoginRequest(

        @Schema(description = "Nombre de usuario", example = "admin")
        String username,

        @Schema(description = "Contraseña del usuario", example = "1234")
        String password

) {
}