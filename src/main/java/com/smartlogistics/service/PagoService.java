package com.smartlogistics.service;

public class PagoService {
    public String cobrar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("Monto inválido");
        return "PAGO-" + (System.currentTimeMillis() % 1_000_000);
    }
}
