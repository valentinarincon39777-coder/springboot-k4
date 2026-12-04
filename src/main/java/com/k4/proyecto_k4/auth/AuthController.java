package com.k4.proyecto_k4.auth;

import com.k4.proyecto_k4.config.JwtService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {
        if ("admin".equals(request.username())
                && "1234".equals(request.password())) {
            String token = jwtService.generateToken(request.username());
            return Map.of("token", token);
        }

        throw new RuntimeException("Credenciales invalidas!");
    }
}