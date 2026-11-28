package com.smartlogistics.model;

public enum EstadoEnvio {
    REGISTRADO("Registrado"),
    EN_TRANSITO("En Tránsito"),
    EN_ALMACEN("En Almacén"),
    ENTREGADO("Entregado");

    private final String texto;

    EstadoEnvio(String texto) { this.texto = texto; }

    public EstadoEnvio siguiente() {
        int i = ordinal() + 1;
        return i < values().length ? values()[i] : null;
    }

    @Override
    public String toString() { return texto; }
}
