package com.smartlogistics.patrones.decorator;

import com.smartlogistics.model.ItemEnvio;

public class MonitoreoTermicoGps extends ServicioAdicional {
    public MonitoreoTermicoGps(ItemEnvio envuelto) { super(envuelto); }

    @Override protected String getNombre()     { return "Monitoreo Térmico GPS"; }
    @Override protected double getCostoExtra() { return 30.0; }
}
