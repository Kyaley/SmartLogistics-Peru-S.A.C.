package com.smartlogistics.repository;

import com.smartlogistics.model.Envio;
import java.util.List;
import java.util.Optional;

public interface EnvioConsulta {
    List<Envio> listarTodos();
    List<Envio> listarPorCliente(String cliente);
    Optional<Envio> buscarPorCodigo(String codigo);
}
