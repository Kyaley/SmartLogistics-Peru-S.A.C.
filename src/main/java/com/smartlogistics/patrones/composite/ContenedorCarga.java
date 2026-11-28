package com.smartlogistics.patrones.composite;

import com.smartlogistics.model.ItemEnvio;
import java.util.ArrayList;
import java.util.List;

public class ContenedorCarga implements ItemEnvio {
    private final String nombre;
    private final List<ItemEnvio> hijos = new ArrayList<>();

    public ContenedorCarga(String nombre) { this.nombre = nombre; }

    public void agregar(ItemEnvio item) { hijos.add(item); }
    public void quitar(ItemEnvio item)  { hijos.remove(item); }
    public int cantidadHijos()          { return hijos.size(); }

    @Override
    public String getDescripcion() {
        return "Contenedor '" + nombre + "' con " + hijos.size() + " elemento(s)";
    }

    @Override
    public double getPesoKg() {
        double total = 0;
        for (ItemEnvio h : hijos) total += h.getPesoKg();  
        return total;
    }

    @Override
    public double getCosto() {
        double total = 0;
        for (ItemEnvio h : hijos) total += h.getCosto();
        return total;
    }
}
