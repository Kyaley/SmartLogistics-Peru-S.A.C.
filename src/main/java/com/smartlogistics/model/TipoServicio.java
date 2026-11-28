package com.smartlogistics.model;

public enum TipoServicio {
    ESTANDAR("Envío Estándar"),
    EXPRESS("Envío Express Urgente"),
    CARGA_PESADA("Carga Pesada"),
    CADENA_FRIO("Cadena de Frío (Refrigerado)");

    private final String nombre;

    TipoServicio(String nombre) { this.nombre = nombre; }

    public String getNombre() { return nombre; }

    @Override
    public String toString() { return nombre; }
}
