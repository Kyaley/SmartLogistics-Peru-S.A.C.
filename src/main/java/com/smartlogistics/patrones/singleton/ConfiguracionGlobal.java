package com.smartlogistics.patrones.singleton;

public class ConfiguracionGlobal {
    private static ConfiguracionGlobal instancia;   

    private double igv = 0.18;                 
    private double recargoCombustible = 0.05;  

    private ConfiguracionGlobal() { }         

    public static synchronized ConfiguracionGlobal getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionGlobal();
        }
        return instancia;
    }

    public double getIgv() { return igv; }
    public double getRecargoCombustible() { return recargoCombustible; }

    public void setIgv(double igv) {
        if (igv < 0 || igv > 1) throw new IllegalArgumentException("El IGV debe estar entre 0 y 100 %");
        this.igv = igv;
    }

    public void setRecargoCombustible(double recargo) {
        if (recargo < 0 || recargo > 1) throw new IllegalArgumentException("El recargo debe estar entre 0 y 100 %");
        this.recargoCombustible = recargo;
    }
}
