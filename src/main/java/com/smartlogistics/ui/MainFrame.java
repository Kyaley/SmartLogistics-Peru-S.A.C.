package com.smartlogistics.ui;

import com.smartlogistics.controller.ConfiguracionController;
import com.smartlogistics.controller.EnvioController;
import com.smartlogistics.model.Usuario;
import java.awt.*;
import javax.swing.*;

public class MainFrame extends JFrame {

    public MainFrame(Usuario usuario, EnvioController envioController, ConfiguracionController configController) {
        super("SmartLogistics Express - " + usuario.getNombre() + " (" + usuario.getRol() + ")");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(980, 600);
        setLocationRelativeTo(null);

        ListaEnviosPanel lista = new ListaEnviosPanel(usuario, envioController);
        RegistroEnvioPanel registro = new RegistroEnvioPanel(usuario, envioController, lista::refrescar);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Registrar envío", registro);
        pestanas.addTab("Envíos", lista);
        if (usuario.getRol().esAdministrador()) {
            pestanas.addTab("Configuración", new ConfiguracionPanel(usuario, configController));
        }

        JButton btnSalir = new JButton("Cerrar sesión");
        btnSalir.addActionListener(e -> System.exit(0));
        JPanel barra = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        barra.add(new JLabel("Usuario: " + usuario.getUsuario() + "   "));
        barra.add(btnSalir);

        setLayout(new BorderLayout());
        add(barra, BorderLayout.NORTH);
        add(pestanas, BorderLayout.CENTER);
    }
}
