package com.smartlogistics.controller;

import com.smartlogistics.model.Usuario;
import com.smartlogistics.service.AuthService;

public class AuthController {
    private final AuthService servicio;

    public AuthController(AuthService servicio) { this.servicio = servicio; }

    public Usuario iniciarSesion(String usuario, String clave) {
        if (usuario == null || usuario.isBlank() || clave == null || clave.isEmpty()) {
            throw new IllegalArgumentException("Ingrese usuario y contraseña");
        }
        return servicio.autenticar(usuario.trim(), clave)
                .orElseThrow(() -> new IllegalArgumentException("Usuario o contraseña incorrectos"));
    }
}
