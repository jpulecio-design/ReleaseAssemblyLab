package modelo;

import java.util.ArrayList;

public abstract class Usuario {//clase abstracta

    protected int id_usuario;
    protected String nombre;
    protected String contraseña;
    protected String tipo_usuario;

    public Usuario() {
    }

    public Usuario(int id_usuario, String nombre, String contraseña, String tipo_usuario) {
        this.id_usuario = id_usuario;
        this.nombre = nombre;
        this.contraseña = contraseña;
        this.tipo_usuario = tipo_usuario;
    }

    public boolean verificar(String contraseña, String tipo) {
        return this.contraseña.equals(contraseña) && this.tipo_usuario.equals(tipo);
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo_usuario() {
        return tipo_usuario;
    }

    public void setTipo_usuario(String tipo_usuario) {
        this.tipo_usuario = tipo_usuario;
    }

    public abstract void mostrarPerfil();

}
