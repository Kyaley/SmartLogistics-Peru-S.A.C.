package com.smartlogistics.patrones.factory;

import com.smartlogistics.model.Envio;
import com.smartlogistics.patrones.builder.GuiaRemision;

public interface FabricaServicio {
    double getTarifaPorKg();
    Empaque crearEmpaque();
    GuiaRemision crearGuia(Envio envio, String numero);
}
