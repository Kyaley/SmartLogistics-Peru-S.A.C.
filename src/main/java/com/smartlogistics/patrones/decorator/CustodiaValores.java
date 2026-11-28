package com.smartlogistics.patrones.decorator;

import com.smartlogistics.model.ItemEnvio;

public class CustodiaValores extends ServicioAdicional {
    public CustodiaValores(ItemEnvio envuelto) { super(envuelto); }

    @Override protected String getNombre()     { return "Custodia de Valores"; }
    @Override protected double getCostoExtra() { return 25.0; }
}
