package com.smartlogistics.patrones.facade;

import com.smartlogistics.model.Envio;
import com.smartlogistics.model.ItemEnvio;
import com.smartlogistics.model.TipoServicio;
import com.smartlogistics.model.Usuario;
import com.smartlogistics.patrones.builder.GuiaRemision;
import com.smartlogistics.patrones.decorator.TipoAdicional;
import com.smartlogistics.patrones.factory.Empaque;
import com.smartlogistics.patrones.factory.FabricaServicio;
import com.smartlogistics.patrones.factory.FabricaServicios;
import com.smartlogistics.patrones.singleton.ConfiguracionGlobal;
import com.smartlogistics.repository.EnvioRepository;
import com.smartlogistics.service.AlmacenService;
import com.smartlogistics.service.PagoService;
import java.util.ArrayList;
import java.util.List;

public class OperacionesLogisticaFacade {
    private final EnvioRepository repositorio;
    private final AlmacenService almacen;
    private final PagoService pagos;

    public OperacionesLogisticaFacade(EnvioRepository repositorio, AlmacenService almacen, PagoService pagos) {
        this.repositorio = repositorio;
        this.almacen = almacen;
        this.pagos = pagos;
    }

    public Cotizacion cotizar(String cliente, String destinatario, String destino, double pesoKg,
                              TipoServicio tipo, List<TipoAdicional> adicionales) {
        validar(destinatario, destino, pesoKg, tipo);
        Envio envio = crearEnvio("SL-PREVIO", cliente, destinatario, destino, pesoKg, tipo);
        return calcular(envio, tipo, adicionales);
    }

    public Envio registrarEnvio(Usuario cliente, String destinatario, String destino, double pesoKg,
                                TipoServicio tipo, List<TipoAdicional> adicionales) {
        validar(destinatario, destino, pesoKg, tipo);

        int numero = repositorio.siguienteNumero();
        String codigo = String.format("SL-%06d", numero);
        Envio envio = crearEnvio(codigo, cliente.getUsuario(), destinatario, destino, pesoKg, tipo);

        Cotizacion cot = calcular(envio, tipo, adicionales);         
        almacen.reservar(pesoKg);                                     
        pagos.cobrar(cot.total());                                    
        GuiaRemision guia = FabricaServicios.obtener(tipo)            
                .crearGuia(envio, String.format("GR-%06d", numero));

        envio.setServicios(String.join(", ", cot.servicios()));
        envio.setCostoTotal(cot.total());
        envio.setGuiaNumero(guia.getNumero());
        envio.setGuiaTexto(guia.toString());
        repositorio.guardar(envio);                                 
        return envio;
    }

    private Envio crearEnvio(String codigo, String cliente, String destinatario, String destino,
                             double pesoKg, TipoServicio tipo) {
        FabricaServicio fabrica = FabricaServicios.obtener(tipo);
        return new Envio(codigo, cliente, destinatario, destino, pesoKg, tipo, fabrica.getTarifaPorKg());
    }

    private Cotizacion calcular(Envio envio, TipoServicio tipo, List<TipoAdicional> adicionales) {
        FabricaServicio fabrica = FabricaServicios.obtener(tipo);
        Empaque empaque = fabrica.crearEmpaque();

        ItemEnvio item = envio;                         
        List<String> nombres = new ArrayList<>();
        for (TipoAdicional a : adicionales) {
            item = a.decorar(item);
            nombres.add(a.getNombre());
        }

        ConfiguracionGlobal cfg = ConfiguracionGlobal.getInstancia();   
        double subtotal = redondear(item.getCosto() + empaque.getCosto());
        double recargo = redondear(subtotal * cfg.getRecargoCombustible());
        double igv = redondear((subtotal + recargo) * cfg.getIgv());
        double total = redondear(subtotal + recargo + igv);
        return new Cotizacion(item.getDescripcion(), nombres, empaque.getNombre(), subtotal, recargo, igv, total);
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;   
    }

    private void validar(String destinatario, String destino, double pesoKg, TipoServicio tipo) {
        if (destinatario == null || destinatario.isBlank()) throw new IllegalArgumentException("Ingrese el destinatario");
        if (destino == null || destino.isBlank()) throw new IllegalArgumentException("Ingrese el destino");
        if (pesoKg <= 0) throw new IllegalArgumentException("El peso debe ser mayor a 0");
        if (tipo == TipoServicio.CARGA_PESADA && pesoKg < 50)
            throw new IllegalArgumentException("La Carga Pesada requiere un peso mínimo de 50 kg");
    }
}
