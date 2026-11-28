package com.smartlogistics.patrones.facade;

import java.util.List;

public record Cotizacion(String descripcion, List<String> servicios, String empaque,
                         double subtotal, double recargo, double igv, double total) {

    public String resumen() {
        StringBuilder sb = new StringBuilder();
        sb.append(descripcion).append("\n");
        sb.append("Empaque: ").append(empaque).append("\n");
        sb.append(String.format("Subtotal (flete + servicios + empaque): S/ %.2f%n", subtotal));
        sb.append(String.format("Recargo combustible                  : S/ %.2f%n", recargo));
        sb.append(String.format("IGV                                  : S/ %.2f%n", igv));
        sb.append(String.format("TOTAL A PAGAR                        : S/ %.2f", total));
        return sb.toString();
    }
}
