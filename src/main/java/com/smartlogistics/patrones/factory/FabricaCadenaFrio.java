package com.smartlogistics.patrones.factory;

import com.smartlogistics.model.Envio;
import com.smartlogistics.patrones.builder.GuiaRemision;

public class FabricaCadenaFrio implements FabricaServicio {
    @Override public double getTarifaPorKg() { return 12.0; }

    @Override public Empaque crearEmpaque() { return new Empaque("Caja térmica con gel refrigerante", 18.0); }

    @Override
    public GuiaRemision crearGuia(Envio e, String numero) {
        return new GuiaRemision.Builder(numero, e.getCliente(), e.getDestinatario(), e.getDestino(), e.getPesoKg())
                .temperatura("2 °C a 8 °C")
                .instrucciones("No exponer al sol")
                .build();
    }
}
