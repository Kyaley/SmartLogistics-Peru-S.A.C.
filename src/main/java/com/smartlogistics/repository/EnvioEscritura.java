package com.smartlogistics.repository;

import com.smartlogistics.model.Envio;

public interface EnvioEscritura {
    void guardar(Envio envio);
    void actualizar(Envio envio);
    void eliminar(String codigo);
}
