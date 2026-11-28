package com.smartlogistics.patrones.decorator;

import com.smartlogistics.model.ItemEnvio;

public class FirmaDigital extends ServicioAdicional {
    public FirmaDigital(ItemEnvio envuelto) { super(envuelto); }

    @Override protected String getNombre()     { return "Entrega con Firma Digital"; }
    @Override protected double getCostoExtra() { return 5.0; }
}
