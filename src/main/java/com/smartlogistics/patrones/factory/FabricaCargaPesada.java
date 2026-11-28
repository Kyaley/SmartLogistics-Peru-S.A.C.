package com.smartlogistics.patrones.factory;

import com.smartlogistics.model.Envio;
import com.smartlogistics.patrones.builder.GuiaRemision;

public class FabricaCargaPesada implements FabricaServicio {
    @Override public double getTarifaPorKg() { return 3.5; }

    @Override public Empaque crearEmpaque() { return new Empaque("Pallet de madera con fleje", 25.0); }

    @Override
    public GuiaRemision crearGuia(Envio e, String numero) {
        return new GuiaRemision.Builder(numero, e.getCliente(), e.getDestinatario(), e.getDestino(), e.getPesoKg())
                .instrucciones("Descarga con montacargas")
                .build();
    }
}
