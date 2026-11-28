package com.smartlogistics.repository;

public interface EnvioRepository extends EnvioConsulta, EnvioEscritura {
    int siguienteNumero();
}
