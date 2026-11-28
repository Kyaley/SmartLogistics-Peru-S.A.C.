package com.smartlogistics.model;

public enum Rol {
    CLIENTE, OPERADOR, ADMINISTRADOR;

    public boolean puedeOperarAlmacen() {
        return this == OPERADOR || this == ADMINISTRADOR;
    }

    public boolean esAdministrador() {
        return this == ADMINISTRADOR;
    }
}
