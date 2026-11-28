package com.smartlogistics.ui;

import com.smartlogistics.controller.EnvioController;
import com.smartlogistics.model.Envio;
import com.smartlogistics.model.Rol;
import com.smartlogistics.model.TipoServicio;
import com.smartlogistics.model.Usuario;
import com.smartlogistics.patrones.decorator.TipoAdicional;
import com.smartlogistics.patrones.facade.Cotizacion;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class RegistroEnvioPanel extends JPanel {
    private final JTextField txtCliente = new JTextField(14);
    private final JTextField txtDestinatario = new JTextField(14);
    private final JTextField txtDestino = new JTextField(14);
    private final JTextField txtPeso = new JTextField(14);
    private final JComboBox<TipoServicio> cmbTipo = new JComboBox<>(TipoServicio.values());
    private final List<JCheckBox> checks = new ArrayList<>();
    private final JTextArea areaResultado = new JTextArea(10, 34);

    private final Usuario usuario;
    private final EnvioController controlador;
    private final Runnable alRegistrar;  

    public RegistroEnvioPanel(Usuario usuario, EnvioController controlador, Runnable alRegistrar) {
        this.usuario = usuario;
        this.controlador = controlador;
        this.alRegistrar = alRegistrar;
        armarPantalla();
    }

    private void armarPantalla() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Datos del envío"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;

        txtCliente.setText(usuario.getRol() == Rol.CLIENTE ? usuario.getUsuario() : "cliente");
        txtCliente.setEnabled(usuario.getRol() != Rol.CLIENTE);
        txtCliente.setEditable(true);

        agregarFila(form, c, 0, "Usuario cliente:", txtCliente);
        agregarFila(form, c, 1, "Destinatario:", txtDestinatario);
        agregarFila(form, c, 2, "Destino:", txtDestino);
        agregarFila(form, c, 3, "Peso (kg):", txtPeso);
        agregarFila(form, c, 4, "Modalidad:", cmbTipo);

        JPanel panelChecks = new JPanel(new GridLayout(0, 1));
        panelChecks.setBorder(BorderFactory.createTitledBorder("Servicios adicionales"));
        for (TipoAdicional a : TipoAdicional.values()) {
            JCheckBox cb = new JCheckBox(a.getNombre());
            checks.add(cb);
            panelChecks.add(cb);
        }
        c.gridx = 0; c.gridy = 5; c.gridwidth = 2;
        form.add(panelChecks, c);

        areaResultado.setEditable(false);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBorder(BorderFactory.createTitledBorder("Cotización / Guía de remisión"));

        JButton btnCotizar = new JButton("Cotizar");
        JButton btnRegistrar = new JButton("Registrar envío");
        JButton btnLimpiar = new JButton("Limpiar");
        btnCotizar.addActionListener(e -> cotizar());
        btnRegistrar.addActionListener(e -> registrar());
        btnLimpiar.addActionListener(e -> limpiar());
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        botones.add(btnCotizar);
        botones.add(btnRegistrar);
        botones.add(btnLimpiar);

        JPanel izquierda = new JPanel(new BorderLayout());   
        izquierda.add(form, BorderLayout.NORTH);
        add(izquierda, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
    }

    private void agregarFila(JPanel p, GridBagConstraints c, int fila, String etiqueta, JComponent campo) {
        c.gridwidth = 1;
        c.gridx = 0; c.gridy = fila; p.add(new JLabel(etiqueta), c);
        c.gridx = 1; p.add(campo, c);
    }

    private List<TipoAdicional> adicionalesElegidos() {
        List<TipoAdicional> r = new ArrayList<>();
        for (int i = 0; i < checks.size(); i++) {
            if (checks.get(i).isSelected()) r.add(TipoAdicional.values()[i]);
        }
        return r;
    }

    private double leerPeso() {
        try {
            return Double.parseDouble(txtPeso.getText().trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("El peso debe ser un número (ej. 12.5)");
        }
    }

    private void cotizar() {
        try {
            Cotizacion cot = controlador.cotizar(usuario, txtCliente.getText(), txtDestinatario.getText(),
                    txtDestino.getText(), leerPeso(), (TipoServicio) cmbTipo.getSelectedItem(), adicionalesElegidos());
            areaResultado.setText(cot.resumen());
        } catch (RuntimeException ex) {
            error(ex.getMessage());
        }
    }

    private void registrar() {
        try {
            Envio envio = controlador.registrar(usuario, txtCliente.getText(), txtDestinatario.getText(),
                    txtDestino.getText(), leerPeso(), (TipoServicio) cmbTipo.getSelectedItem(), adicionalesElegidos());
            areaResultado.setText("ENVÍO REGISTRADO: " + envio.getCodigo() + "\n"
                    + String.format("Total cobrado: S/ %.2f%n%n", envio.getCostoTotal())
                    + envio.getGuiaTexto());
            alRegistrar.run();
        } catch (RuntimeException ex) {
            error(ex.getMessage());
        }
    }

    private void limpiar() {
        txtDestinatario.setText("");
        txtDestino.setText("");
        txtPeso.setText("");
        cmbTipo.setSelectedIndex(0);
        checks.forEach(cb -> cb.setSelected(false));
        areaResultado.setText("");
    }

    private void error(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }
}
