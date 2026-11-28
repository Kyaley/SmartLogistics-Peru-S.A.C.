package com.smartlogistics.patrones.adapter;

public class AdaptadorRastreoGps implements RastreoGps {
    private final ProveedorGpsSatelital proveedor;

    public AdaptadorRastreoGps(ProveedorGpsSatelital proveedor) { this.proveedor = proveedor; }

    @Override
    public String ubicacionActual(String codigoEnvio) {
        int idDispositivo = Math.abs(codigoEnvio.hashCode());          
        String raw = proveedor.consultarPosicionRaw(idDispositivo); 
        String[] partes = raw.split(";");
        String lat = partes[0].split("=")[1];
        String lon = partes[1].split("=")[1];
        return "Latitud " + lat + " , Longitud " + lon;             
    }
}
