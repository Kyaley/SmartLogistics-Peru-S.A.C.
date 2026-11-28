package com.smartlogistics.repository;

import com.smartlogistics.model.Envio;
import com.smartlogistics.model.EstadoEnvio;
import com.smartlogistics.model.TipoServicio;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class XmlEnvioRepository implements EnvioRepository {
    private final File archivo;
    private final List<Envio> envios = new ArrayList<>();

    public XmlEnvioRepository(String ruta) {
        this.archivo = new File(ruta);
        if (archivo.exists()) cargar();
    }

    @Override public List<Envio> listarTodos() { return new ArrayList<>(envios); }

    @Override
    public List<Envio> listarPorCliente(String cliente) {
        List<Envio> r = new ArrayList<>();
        for (Envio e : envios) if (e.getCliente().equalsIgnoreCase(cliente)) r.add(e);
        return r;
    }

    @Override
    public Optional<Envio> buscarPorCodigo(String codigo) {
        return envios.stream().filter(e -> e.getCodigo().equals(codigo)).findFirst();
    }

    @Override
    public int siguienteNumero() {
        int mayor = 0;
        for (Envio e : envios) {
            int n = Integer.parseInt(e.getCodigo().substring(3));   
            if (n > mayor) mayor = n;
        }
        return mayor + 1;
    }

    @Override public void guardar(Envio envio)    { envios.add(envio); volcarAArchivo(); }
    @Override public void actualizar(Envio envio) { volcarAArchivo(); }  
    @Override public void eliminar(String codigo) { envios.removeIf(e -> e.getCodigo().equals(codigo)); volcarAArchivo(); }

    private void cargar() {
        try {
            Document doc = XmlArchivo.leer(archivo);
            NodeList nodos = doc.getElementsByTagName("envio");
            for (int i = 0; i < nodos.getLength(); i++) {
                Element x = (Element) nodos.item(i);
                Envio e = new Envio(x.getAttribute("codigo"), x.getAttribute("cliente"),
                        x.getAttribute("destinatario"), x.getAttribute("destino"),
                        Double.parseDouble(x.getAttribute("peso")),
                        TipoServicio.valueOf(x.getAttribute("tipo")),
                        Double.parseDouble(x.getAttribute("tarifa")));
                e.setEstado(EstadoEnvio.valueOf(x.getAttribute("estado")));
                e.setServicios(x.getAttribute("servicios"));
                e.setGuiaNumero(x.getAttribute("guiaNumero"));
                e.setCostoTotal(Double.parseDouble(x.getAttribute("costoTotal")));
                NodeList g = x.getElementsByTagName("guia");
                if (g.getLength() > 0) e.setGuiaTexto(g.item(0).getTextContent());
                envios.add(e);
            }
        } catch (Exception ex) {
            throw new RuntimeException("No se pudo leer " + archivo + ": " + ex.getMessage(), ex);
        }
    }

    private void volcarAArchivo() {
        try {
            Document doc = XmlArchivo.nuevo();
            Element raiz = doc.createElement("envios");
            doc.appendChild(raiz);
            for (Envio e : envios) {
                Element x = doc.createElement("envio");
                x.setAttribute("codigo", e.getCodigo());
                x.setAttribute("cliente", e.getCliente());
                x.setAttribute("destinatario", e.getDestinatario());
                x.setAttribute("destino", e.getDestino());
                x.setAttribute("peso", String.valueOf(e.getPesoKg()));
                x.setAttribute("tipo", e.getTipo().name());
                x.setAttribute("tarifa", String.valueOf(e.getTarifaPorKg()));
                x.setAttribute("estado", e.getEstado().name());
                x.setAttribute("servicios", e.getServicios());
                x.setAttribute("guiaNumero", e.getGuiaNumero());
                x.setAttribute("costoTotal", String.valueOf(e.getCostoTotal()));
                Element g = doc.createElement("guia");
                g.setTextContent(e.getGuiaTexto());
                x.appendChild(g);
                raiz.appendChild(x);
            }
            XmlArchivo.guardar(doc, archivo);
        } catch (Exception ex) {
            throw new RuntimeException("No se pudo guardar " + archivo + ": " + ex.getMessage(), ex);
        }
    }
}
