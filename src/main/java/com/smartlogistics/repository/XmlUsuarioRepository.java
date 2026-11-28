package com.smartlogistics.repository;

import com.smartlogistics.model.Rol;
import com.smartlogistics.model.Usuario;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class XmlUsuarioRepository implements UsuarioRepository {
    private final File archivo;
    private final List<Usuario> usuarios = new ArrayList<>();

    public XmlUsuarioRepository(String ruta) {
        this.archivo = new File(ruta);
        if (archivo.exists()) cargar(); else sembrarDatosIniciales();
    }

    @Override
    public Optional<Usuario> buscarPorUsuario(String usuario) {
        return usuarios.stream().filter(u -> u.getUsuario().equalsIgnoreCase(usuario)).findFirst();
    }

    private void sembrarDatosIniciales() {
        usuarios.add(new Usuario("admin", "admin123", "Administrador General", Rol.ADMINISTRADOR));
        usuarios.add(new Usuario("operador", "oper123", "Operador de Almacén", Rol.OPERADOR));
        usuarios.add(new Usuario("cliente", "cli123", "Cliente de Prueba", Rol.CLIENTE));
        usuarios.add(new Usuario("cliente2", "cli123", "Segundo Cliente", Rol.CLIENTE));
        guardar();
    }

    private void cargar() {
        try {
            Document doc = XmlArchivo.leer(archivo);
            NodeList nodos = doc.getElementsByTagName("usuario");
            for (int i = 0; i < nodos.getLength(); i++) {
                Element e = (Element) nodos.item(i);
                usuarios.add(new Usuario(e.getAttribute("usuario"), e.getAttribute("clave"),
                        e.getAttribute("nombre"), Rol.valueOf(e.getAttribute("rol"))));
            }
        } catch (Exception ex) {
            throw new RuntimeException("No se pudo leer " + archivo + ": " + ex.getMessage(), ex);
        }
    }

    private void guardar() {
        try {
            Document doc = XmlArchivo.nuevo();
            Element raiz = doc.createElement("usuarios");
            doc.appendChild(raiz);
            for (Usuario u : usuarios) {
                Element e = doc.createElement("usuario");
                e.setAttribute("usuario", u.getUsuario());
                e.setAttribute("clave", u.getClave());
                e.setAttribute("nombre", u.getNombre());
                e.setAttribute("rol", u.getRol().name());
                raiz.appendChild(e);
            }
            XmlArchivo.guardar(doc, archivo);
        } catch (Exception ex) {
            throw new RuntimeException("No se pudo guardar " + archivo + ": " + ex.getMessage(), ex);
        }
    }
}
