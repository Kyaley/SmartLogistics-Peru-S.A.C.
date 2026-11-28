package com.smartlogistics.patrones.factory;

import com.smartlogistics.model.Envio;
import com.smartlogistics.patrones.builder.GuiaRemision;

public class FabricaExpress implements FabricaServicio {
    @Override public double getTarifaPorKg() { return 9.0; }

    @Override public Empaque crearEmpaque() { return new Empaque("Sobre/caja reforzada express", 6.0); }

    @Override
    public GuiaRemision crearGuia(Envio e, String numero) {
        return new GuiaRemision.Builder(numero, e.getCliente(), e.getDestinatario(), e.getDestino(), e.getPesoKg())
                .prioridad("URGENTE - 24 horas")
                .requiereFirma(true)
                .build();
    }
}
