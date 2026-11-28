package com.smartlogistics.patrones.factory;

import com.smartlogistics.model.TipoServicio;
import java.util.EnumMap;
import java.util.Map;

public class FabricaServicios {
    private static final Map<TipoServicio, FabricaServicio> FABRICAS = new EnumMap<>(TipoServicio.class);

    static {
        FABRICAS.put(TipoServicio.ESTANDAR, new FabricaEstandar());
        FABRICAS.put(TipoServicio.EXPRESS, new FabricaExpress());
        FABRICAS.put(TipoServicio.CARGA_PESADA, new FabricaCargaPesada());
        FABRICAS.put(TipoServicio.CADENA_FRIO, new FabricaCadenaFrio());
    }

    private FabricaServicios() { }

    public static FabricaServicio obtener(TipoServicio tipo) {
        return FABRICAS.get(tipo);
    }
}
