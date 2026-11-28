package com.smartlogistics.ui;

import com.smartlogistics.controller.ConfiguracionController;
import com.smartlogistics.model.Usuario;
import java.awt.*;
import javax.swing.*;

public class ConfiguracionPanel extends JPanel {
    private final JTextField txtIgv = new JTextField(8);
    private final JTextField txtRecargo = new JTextField(8);

    public ConfiguracionPanel(Usuario usuario, ConfiguracionController controlador) {
        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);

        txtIgv.setText(String.valueOf(controlador.getIgv() * 100));
        txtRecargo.setText(String.valueOf(controlador.getRecargoCombustible() * 100));

        c.gridx = 0; c.gridy = 0; add(new JLabel("IGV (%):"), c);
        c.gridx = 1; add(txtIgv, c);
        c.gridx = 0; c.gridy = 1; add(new JLabel("Recargo combustible (%):"), c);
        c.gridx = 1; add(txtRecargo, c);

        JButton btnGuardar = new JButton("Guardar configuración");
        c.gridx = 0; c.gridy = 2; c.gridwidth = 2;
        add(btnGuardar, c);

        btnGuardar.addActionListener(e -> {
            try {
                double igv = Double.parseDouble(txtIgv.getText().replace(',', '.')) / 100;
                double rec = Double.parseDouble(txtRecargo.getText().replace(',', '.')) / 100;
                controlador.actualizar(usuario, igv, rec);
                JOptionPane.showMessageDialog(this, "Configuración actualizada");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Ingrese números válidos", "Aviso", JOptionPane.WARNING_MESSAGE);
            } catch (RuntimeException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
            }
        });
    }
}
