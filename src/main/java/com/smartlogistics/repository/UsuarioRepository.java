package com.smartlogistics.repository;

import com.smartlogistics.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository {
    Optional<Usuario> buscarPorUsuario(String usuario);
}
