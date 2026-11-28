package com.smartlogistics.patrones.builder;

public class GuiaRemision {
    private final String numero;
    private final String remitente;
    private final String destinatario;
    private final String destino;
    private final double pesoKg;
    private final String temperatura;      
    private final String prioridad;        
    private final String instrucciones;
    private final boolean requiereFirma;

    private GuiaRemision(Builder b) {
        this.numero = b.numero;
        this.remitente = b.remitente;
        this.destinatario = b.destinatario;
        this.destino = b.destino;
        this.pesoKg = b.pesoKg;
        this.temperatura = b.temperatura;
        this.prioridad = b.prioridad;
        this.instrucciones = b.instrucciones;
        this.requiereFirma = b.requiereFirma;
    }

    public String getNumero() { return numero; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("GUÍA DE REMISIÓN N° ").append(numero).append("\n");
        sb.append("Remitente    : ").append(remitente).append("\n");
        sb.append("Destinatario : ").append(destinatario).append("\n");
        sb.append("Destino      : ").append(destino).append("\n");
        sb.append("Peso         : ").append(pesoKg).append(" kg\n");
        if (temperatura != null)   sb.append("Temperatura  : ").append(temperatura).append("\n");
        if (prioridad != null)     sb.append("Prioridad    : ").append(prioridad).append("\n");
        if (instrucciones != null) sb.append("Instrucciones: ").append(instrucciones).append("\n");
        sb.append("Firma requerida: ").append(requiereFirma ? "Sí" : "No");
        return sb.toString();
    }

    public static class Builder {
        private final String numero, remitente, destinatario, destino;
        private final double pesoKg;
        private String temperatura, prioridad, instrucciones;
        private boolean requiereFirma;

        public Builder(String numero, String remitente, String destinatario, String destino, double pesoKg) {
            this.numero = numero;
            this.remitente = remitente;
            this.destinatario = destinatario;
            this.destino = destino;
            this.pesoKg = pesoKg;
        }

        public Builder temperatura(String t)     { this.temperatura = t; return this; }
        public Builder prioridad(String p)       { this.prioridad = p; return this; }
        public Builder instrucciones(String i)   { this.instrucciones = i; return this; }
        public Builder requiereFirma(boolean f)  { this.requiereFirma = f; return this; }

        public GuiaRemision build() { return new GuiaRemision(this); }
    }
}
