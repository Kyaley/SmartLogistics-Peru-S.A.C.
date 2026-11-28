package com.smartlogistics.model;

public class Envio implements ItemEnvio {
    private final String codigo;
    private final String cliente;       
    private final String destinatario;
    private final String destino;
    private final double pesoKg;
    private final TipoServicio tipo;
    private final double tarifaPorKg;
    private EstadoEnvio estado = EstadoEnvio.REGISTRADO;

    private String servicios = "";
    private String guiaNumero = "";
    private String guiaTexto = "";
    private double costoTotal;

    public Envio(String codigo, String cliente, String destinatario, String destino,
                 double pesoKg, TipoServicio tipo, double tarifaPorKg) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.destinatario = destinatario;
        this.destino = destino;
        this.pesoKg = pesoKg;
        this.tipo = tipo;
        this.tarifaPorKg = tarifaPorKg;
    }

    @Override public String getDescripcion() {
        return "Envío " + codigo + " (" + tipo.getNombre() + ", " + pesoKg + " kg)";
    }
    @Override public double getPesoKg() { return pesoKg; }
    /** Experto en Información: el envío conoce su peso y su tarifa, él calcula su flete base. */
    @Override public double getCosto()  { return pesoKg * tarifaPorKg; }

    public boolean avanzarEstado() {
        EstadoEnvio sig = estado.siguiente();
        if (sig == null) return false;
        estado = sig;
        return true;
    }

    public String getCodigo()        { return codigo; }
    public String getCliente()       { return cliente; }
    public String getDestinatario()  { return destinatario; }
    public String getDestino()       { return destino; }
    public TipoServicio getTipo()    { return tipo; }
    public double getTarifaPorKg()   { return tarifaPorKg; }
    public EstadoEnvio getEstado()   { return estado; }
    public void setEstado(EstadoEnvio estado) { this.estado = estado; }
    public String getServicios()     { return servicios; }
    public void setServicios(String servicios) { this.servicios = servicios; }
    public String getGuiaNumero()    { return guiaNumero; }
    public void setGuiaNumero(String guiaNumero) { this.guiaNumero = guiaNumero; }
    public String getGuiaTexto()     { return guiaTexto; }
    public void setGuiaTexto(String guiaTexto) { this.guiaTexto = guiaTexto; }
    public double getCostoTotal()    { return costoTotal; }
    public void setCostoTotal(double costoTotal) { this.costoTotal = costoTotal; }
}
