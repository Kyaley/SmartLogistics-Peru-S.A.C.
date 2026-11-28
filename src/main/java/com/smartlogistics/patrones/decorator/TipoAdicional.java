package com.smartlogistics.patrones.decorator;

import com.smartlogistics.model.ItemEnvio;
import java.util.function.Function;

public enum TipoAdicional {
    SEGURO("Seguro Contra Todo Riesgo", SeguroTodoRiesgo::new),
    CUSTODIA("Custodia de Valores", CustodiaValores::new),
    FIRMA("Entrega con Firma Digital", FirmaDigital::new),
    MONITOREO("Monitoreo Térmico GPS", MonitoreoTermicoGps::new);

    private final String nombre;
    private final Function<ItemEnvio, ItemEnvio> fabricaDecorador;

    TipoAdicional(String nombre, Function<ItemEnvio, ItemEnvio> fabricaDecorador) {
        this.nombre = nombre;
        this.fabricaDecorador = fabricaDecorador;
    }

    public ItemEnvio decorar(ItemEnvio item) { return fabricaDecorador.apply(item); }

    public String getNombre() { return nombre; }

    @Override public String toString() { return nombre; }
}
