package com.smartlogistics.controller;

import com.smartlogistics.model.Usuario;
import com.smartlogistics.patrones.singleton.ConfiguracionGlobal;

public class ConfiguracionController {
    private final ConfiguracionGlobal config = ConfiguracionGlobal.getInstancia();

    public double getIgv()                 { return config.getIgv(); }
    public double getRecargoCombustible()  { return config.getRecargoCombustible(); }

    public void actualizar(Usuario actor, double igv, double recargo) {
        if (!actor.getRol().esAdministrador()) throw new SecurityException("Solo el administrador puede cambiar la configuración");
        config.setIgv(igv);
        config.setRecargoCombustible(recargo);
    }
}
