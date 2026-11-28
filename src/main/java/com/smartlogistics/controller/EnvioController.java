package com.smartlogistics.controller;

import com.smartlogistics.model.Envio;
import com.smartlogistics.model.Rol;
import com.smartlogistics.model.TipoServicio;
import com.smartlogistics.model.Usuario;
import com.smartlogistics.patrones.adapter.RastreoGps;
import com.smartlogistics.patrones.composite.ContenedorCarga;
import com.smartlogistics.patrones.decorator.TipoAdicional;
import com.smartlogistics.patrones.facade.Cotizacion;
import com.smartlogistics.patrones.facade.OperacionesLogisticaFacade;
import com.smartlogistics.repository.EnvioRepository;
import com.smartlogistics.repository.UsuarioRepository;
import java.util.List;

public class EnvioController {
    private final OperacionesLogisticaFacade fachada;
    private final EnvioRepository envios;
    private final UsuarioRepository usuarios;
    private final RastreoGps rastreo;

    public EnvioController(OperacionesLogisticaFacade fachada, EnvioRepository envios,
                           UsuarioRepository usuarios, RastreoGps rastreo) {
        this.fachada = fachada;
        this.envios = envios;
        this.usuarios = usuarios;
        this.rastreo = rastreo;
    }

    public Cotizacion cotizar(Usuario actor, String usuarioCliente, String destinatario, String destino,
                              double peso, TipoServicio tipo, List<TipoAdicional> adicionales) {
        Usuario cliente = resolverCliente(actor, usuarioCliente);
        return fachada.cotizar(cliente.getUsuario(), destinatario, destino, peso, tipo, adicionales);
    }

    public Envio registrar(Usuario actor, String usuarioCliente, String destinatario, String destino,
                           double peso, TipoServicio tipo, List<TipoAdicional> adicionales) {
        Usuario cliente = resolverCliente(actor, usuarioCliente);
        return fachada.registrarEnvio(cliente, destinatario, destino, peso, tipo, adicionales);
    }

    public List<Envio> listar(Usuario actor) {
        return actor.getRol() == Rol.CLIENTE ? envios.listarPorCliente(actor.getUsuario()) : envios.listarTodos();
    }

    public void avanzarEstado(Usuario actor, String codigo) {
        if (!actor.getRol().puedeOperarAlmacen()) throw new SecurityException("Solo el operador o administrador puede cambiar estados");
        Envio e = buscar(codigo);
        if (!e.avanzarEstado()) throw new IllegalStateException("El envío ya fue entregado");
        envios.actualizar(e);
    }

    public void eliminar(Usuario actor, String codigo) {
        if (!actor.getRol().esAdministrador()) throw new SecurityException("Solo el administrador puede eliminar envíos");
        envios.eliminar(codigo);
    }

    public ContenedorCarga consolidar(String nombre, List<String> codigos) {
        if (codigos.isEmpty()) throw new IllegalArgumentException("Seleccione al menos un envío");
        ContenedorCarga caja = new ContenedorCarga(nombre);
        for (String c : codigos) caja.agregar(buscar(c));
        return caja;
    }

    public String rastrear(String codigo) { return rastreo.ubicacionActual(codigo); }

    public Envio buscar(String codigo) {
        return envios.buscarPorCodigo(codigo).orElseThrow(() -> new IllegalArgumentException("Envío no encontrado: " + codigo));
    }

    private Usuario resolverCliente(Usuario actor, String usuarioCliente) {
        if (actor.getRol() == Rol.CLIENTE) return actor;
        return usuarios.buscarPorUsuario(usuarioCliente == null ? "" : usuarioCliente.trim())
                .filter(u -> u.getRol() == Rol.CLIENTE)
                .orElseThrow(() -> new IllegalArgumentException("El usuario cliente indicado no existe"));
    }
}
