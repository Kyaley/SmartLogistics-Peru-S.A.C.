package com.smartlogistics.patrones.decorator;

import com.smartlogistics.model.ItemEnvio;

public abstract class ServicioAdicional implements ItemEnvio {
    protected final ItemEnvio envuelto;

    protected ServicioAdicional(ItemEnvio envuelto) { this.envuelto = envuelto; }

    protected abstract String getNombre();
    protected abstract double getCostoExtra();

    @Override public String getDescripcion() { return envuelto.getDescripcion() + " + " + getNombre(); }
    @Override public double getPesoKg()      { return envuelto.getPesoKg(); }
    @Override public double getCosto()       { return envuelto.getCosto() + getCostoExtra(); }
}
