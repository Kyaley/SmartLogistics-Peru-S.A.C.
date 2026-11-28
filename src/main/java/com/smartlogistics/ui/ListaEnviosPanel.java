package com.smartlogistics.ui;

import com.smartlogistics.controller.EnvioController;
import com.smartlogistics.model.Envio;
import com.smartlogistics.model.Usuario;
import com.smartlogistics.patrones.composite.ContenedorCarga;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ListaEnviosPanel extends JPanel {
    private static final String[] COLUMNAS = {"Código", "Cliente", "Destinatario", "Destino", "Peso (kg)",
            "Modalidad", "Estado", "Servicios", "Total (S/)"};

    private final DefaultTableModel modelo = new DefaultTableModel(COLUMNAS, 0) {
        @Override public boolean isCellEditable(int fila, int col) { return false; }
    };
    private final JTable tabla = new JTable(modelo);
    private final Usuario usuario;
    private final EnvioController controlador;

    public ListaEnviosPanel(Usuario usuario, EnvioController controlador) {
        this.usuario = usuario;
        this.controlador = controlador;
        armarPantalla();
        refrescar();
    }

    private void armarPantalla() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        int[] anchos = {80, 80, 110, 90, 70, 150, 90, 230, 80};
        for (int i = 0; i < anchos.length; i++) tabla.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        tabla.setRowHeight(22);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JButton btnRefrescar = new JButton("Refrescar");
        JButton btnAvanzar = new JButton("Avanzar estado");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnGuia = new JButton("Ver guía");
        JButton btnConsolidar = new JButton("Consolidar en Caja Máster");
        JButton btnRastrear = new JButton("Rastrear GPS");

        btnAvanzar.setEnabled(usuario.getRol().puedeOperarAlmacen());
        btnEliminar.setEnabled(usuario.getRol().esAdministrador());

        btnRefrescar.addActionListener(e -> refrescar());
        btnAvanzar.addActionListener(e -> avanzarEstado());
        btnEliminar.addActionListener(e -> eliminar());
        btnGuia.addActionListener(e -> verGuia());
        btnConsolidar.addActionListener(e -> consolidar());
        btnRastrear.addActionListener(e -> rastrear());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        for (JButton b : new JButton[]{btnRefrescar, btnAvanzar, btnEliminar, btnGuia, btnConsolidar, btnRastrear}) {
            botones.add(b);
        }
        add(botones, BorderLayout.SOUTH);
    }

    public void refrescar() {
        modelo.setRowCount(0);
        for (Envio e : controlador.listar(usuario)) {
            modelo.addRow(new Object[]{e.getCodigo(), e.getCliente(), e.getDestinatario(), e.getDestino(),
                    e.getPesoKg(), e.getTipo(), e.getEstado(),
                    e.getServicios().isEmpty() ? "-" : e.getServicios(),
                    String.format("%.2f", e.getCostoTotal())});
        }
    }

    private List<String> codigosSeleccionados() {
        List<String> r = new ArrayList<>();
        for (int fila : tabla.getSelectedRows()) r.add((String) modelo.getValueAt(fila, 0));
        return r;
    }

    private String unSoloCodigo() {
        List<String> c = codigosSeleccionados();
        if (c.size() != 1) throw new IllegalArgumentException("Seleccione exactamente un envío de la tabla");
        return c.get(0);
    }

    private void avanzarEstado() {
        ejecutar(() -> {
            controlador.avanzarEstado(usuario, unSoloCodigo());
            refrescar();
        });
    }

    private void eliminar() {
        ejecutar(() -> {
            String codigo = unSoloCodigo();
            int r = JOptionPane.showConfirmDialog(this, "¿Eliminar el envío " + codigo + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) {
                controlador.eliminar(usuario, codigo);
                refrescar();
            }
        });
    }

    private void verGuia() {
        ejecutar(() -> {
            Envio e = controlador.buscar(unSoloCodigo());
            JTextArea area = new JTextArea(e.getGuiaTexto(), 10, 40);
            area.setEditable(false);
            area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
            JOptionPane.showMessageDialog(this, new JScrollPane(area), "Guía " + e.getGuiaNumero(), JOptionPane.INFORMATION_MESSAGE);
        });
    }

    private void consolidar() {
        ejecutar(() -> {
            ContenedorCarga caja = controlador.consolidar("Caja Máster", codigosSeleccionados());
            JOptionPane.showMessageDialog(this,
                    caja.getDescripcion() + "\n"
                            + String.format("Peso total      : %.2f kg%n", caja.getPesoKg())
                            + String.format("Flete base total: S/ %.2f", caja.getCosto()),
                    "Consolidación de carga (Composite)", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    private void rastrear() {
        ejecutar(() -> {
            String codigo = unSoloCodigo();
            JOptionPane.showMessageDialog(this, "Envío " + codigo + "\n" + controlador.rastrear(codigo),
                    "Rastreo satelital GPS (Adapter)", JOptionPane.INFORMATION_MESSAGE);
        });
    }

    private void ejecutar(Runnable accion) {
        try {
            accion.run();
        } catch (RuntimeException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }
}
