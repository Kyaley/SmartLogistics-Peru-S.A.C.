package com.smartlogistics.ui;

import com.smartlogistics.controller.AuthController;
import com.smartlogistics.controller.ConfiguracionController;
import com.smartlogistics.controller.EnvioController;
import com.smartlogistics.model.Usuario;
import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {
    private final JTextField txtUsuario = new JTextField(16);
    private final JPasswordField txtClave = new JPasswordField(16);
    private final JLabel lblMensaje = new JLabel(" ");

    private final AuthController authController;
    private final EnvioController envioController;
    private final ConfiguracionController configController;

    public LoginFrame(AuthController auth, EnvioController envio, ConfiguracionController config) {
        super("SmartLogistics Express - Inicio de sesión");
        this.authController = auth;
        this.envioController = envio;
        this.configController = config;
        armarPantalla();
    }

    private void armarPantalla() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("SmartLogistics Express", SwingConstants.CENTER);
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 22f));
        titulo.setForeground(new Color(0, 70, 140));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2;
        panel.add(titulo, c);

        c.gridy = 1;
        panel.add(new JLabel("Sistema de gestión logística y envíos", SwingConstants.CENTER), c);

        c.gridwidth = 1; c.gridy = 2; c.gridx = 0;
        panel.add(new JLabel("Usuario:"), c);
        c.gridx = 1; panel.add(txtUsuario, c);

        c.gridy = 3; c.gridx = 0;
        panel.add(new JLabel("Contraseña:"), c);
        c.gridx = 1; panel.add(txtClave, c);

        JButton btnIngresar = new JButton("Ingresar");
        c.gridy = 4; c.gridx = 0; c.gridwidth = 2;
        panel.add(btnIngresar, c);

        lblMensaje.setForeground(Color.RED);
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);
        c.gridy = 5;
        panel.add(lblMensaje, c);

        JLabel ayuda = new JLabel("<html><center>Usuarios de prueba:<br>admin / admin123 &nbsp; operador / oper123<br>cliente / cli123</center></html>",
                SwingConstants.CENTER);
        ayuda.setForeground(Color.GRAY);
        c.gridy = 6;
        panel.add(ayuda, c);

        btnIngresar.addActionListener(e -> ingresar());
        txtClave.addActionListener(e -> ingresar());
        getRootPane().setDefaultButton(btnIngresar);

        setContentPane(panel);
        pack();
        setLocationRelativeTo(null);
    }

    private void ingresar() {
        try {
            Usuario u = authController.iniciarSesion(txtUsuario.getText(), new String(txtClave.getPassword()));
            new MainFrame(u, envioController, configController).setVisible(true);
            dispose();
        } catch (IllegalArgumentException ex) {
            lblMensaje.setText(ex.getMessage());
        }
    }
}
