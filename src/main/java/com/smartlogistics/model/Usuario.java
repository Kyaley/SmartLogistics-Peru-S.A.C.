package com.smartlogistics.model;

public class Usuario {
    private final String usuario;
    private final String clave;
    private final String nombre;
    private final Rol rol;

    public Usuario(String usuario, String clave, String nombre, Rol rol) {
        this.usuario = usuario;
        this.clave = clave;
        this.nombre = nombre;
        this.rol = rol;
    }

    public String getUsuario() { return usuario; }
    public String getClave()   { return clave; }
    public String getNombre()  { return nombre; }
    public Rol getRol()        { return rol; }

    public boolean claveCoincide(String claveIngresada) {
        return clave.equals(claveIngresada);
    }
}
