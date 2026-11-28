package com.smartlogistics.patrones.factory;

import com.smartlogistics.model.Envio;
import com.smartlogistics.patrones.builder.GuiaRemision;

public class FabricaEstandar implements FabricaServicio {
    @Override public double getTarifaPorKg() { return 5.0; }

    @Override public Empaque crearEmpaque() { return new Empaque("Caja de cartón estándar", 3.0); }

    @Override
    public GuiaRemision crearGuia(Envio e, String numero) {
        return new GuiaRemision.Builder(numero, e.getCliente(), e.getDestinatario(), e.getDestino(), e.getPesoKg())
                .instrucciones("Entrega en horario de oficina")
                .build();
    }
}
