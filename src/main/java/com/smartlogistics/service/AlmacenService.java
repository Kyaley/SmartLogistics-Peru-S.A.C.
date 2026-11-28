package com.smartlogistics.service;

import com.smartlogistics.model.Envio;
import com.smartlogistics.model.EstadoEnvio;
import com.smartlogistics.repository.EnvioConsulta;

public class AlmacenService {
    public static final double CAPACIDAD_KG = 5000;
    private final EnvioConsulta consulta;

    public AlmacenService(EnvioConsulta consulta) { this.consulta = consulta; }

    public double kgOcupados() {
        double total = 0;
        for (Envio e : consulta.listarTodos()) {
            if (e.getEstado() != EstadoEnvio.ENTREGADO) total += e.getPesoKg();
        }
        return total;
    }

    public void reservar(double pesoKg) {
        if (kgOcupados() + pesoKg > CAPACIDAD_KG) {
            throw new IllegalStateException("Almacén sin capacidad suficiente (máx. " + CAPACIDAD_KG + " kg)");
        }
    }
}
