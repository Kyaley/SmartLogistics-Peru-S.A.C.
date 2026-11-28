package com.smartlogistics;

import com.smartlogistics.controller.AuthController;
import com.smartlogistics.controller.ConfiguracionController;
import com.smartlogistics.controller.EnvioController;
import com.smartlogistics.patrones.adapter.AdaptadorRastreoGps;
import com.smartlogistics.patrones.adapter.ProveedorGpsSatelital;
import com.smartlogistics.patrones.adapter.RastreoGps;
import com.smartlogistics.patrones.facade.OperacionesLogisticaFacade;
import com.smartlogistics.repository.EnvioRepository;
import com.smartlogistics.repository.UsuarioRepository;
import com.smartlogistics.repository.XmlEnvioRepository;
import com.smartlogistics.repository.XmlUsuarioRepository;
import com.smartlogistics.service.AlmacenService;
import com.smartlogistics.service.AuthService;
import com.smartlogistics.service.PagoService;
import com.smartlogistics.ui.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        UsuarioRepository usuarios = new XmlUsuarioRepository("data/usuarios.xml");
        EnvioRepository envios = new XmlEnvioRepository("data/envios.xml");

        AuthService authService = new AuthService(usuarios);
        AlmacenService almacen = new AlmacenService(envios);
        PagoService pagos = new PagoService();
        RastreoGps rastreo = new AdaptadorRastreoGps(new ProveedorGpsSatelital());
        OperacionesLogisticaFacade fachada = new OperacionesLogisticaFacade(envios, almacen, pagos);

        AuthController authController = new AuthController(authService);
        EnvioController envioController = new EnvioController(fachada, envios, usuarios, rastreo);
        ConfiguracionController configController = new ConfiguracionController();

        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignorada) { }
            new LoginFrame(authController, envioController, configController).setVisible(true);
        });
    }
}
