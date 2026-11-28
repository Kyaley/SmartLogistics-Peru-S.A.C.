package com.smartlogistics.patrones.decorator;

import com.smartlogistics.model.ItemEnvio;

public class SeguroTodoRiesgo extends ServicioAdicional {
    public SeguroTodoRiesgo(ItemEnvio envuelto) { super(envuelto); }

    @Override protected String getNombre()     { return "Seguro Contra Todo Riesgo"; }
    @Override protected double getCostoExtra() { return envuelto.getCosto() * 0.03; }   // 3 % del flete
}
