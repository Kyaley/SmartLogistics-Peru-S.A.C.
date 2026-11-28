package com.smartlogistics.patrones.adapter;

public class ProveedorGpsSatelital {
    public String consultarPosicionRaw(int idDispositivo) {
        double lat = -12.0464 + (idDispositivo % 50) * 0.11;   
        double lon = -77.0428 + (idDispositivo % 40) * 0.13;
        return String.format("LAT=%.4f;LON=%.4f;SAT=OK", lat, lon);
    }
}
