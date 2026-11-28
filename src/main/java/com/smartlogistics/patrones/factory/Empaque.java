package com.smartlogistics.patrones.factory;

public class Empaque {
    private final String nombre;
    private final double costo;

    public Empaque(String nombre, double costo) {
        this.nombre = nombre;
        this.costo = costo;
    }

    public String getNombre() { return nombre; }
    public double getCosto()  { return costo; }
}
