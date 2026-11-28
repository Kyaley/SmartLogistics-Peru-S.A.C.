package com.smartlogistics.service;

import com.smartlogistics.model.Usuario;
import com.smartlogistics.repository.UsuarioRepository;
import java.util.Optional;

public class AuthService {
    private final UsuarioRepository repositorio;

    public AuthService(UsuarioRepository repositorio) { this.repositorio = repositorio; }

    public Optional<Usuario> autenticar(String usuario, String clave) {
        return repositorio.buscarPorUsuario(usuario).filter(u -> u.claveCoincide(clave));
    }
}
