package modelo;

public class Administrador extends Usuario {//herencia

    private int id_admi;
    private String permisos;

    public Administrador() {
    }

    public Administrador(int id_usuario, String nombre, String contraseña) {
        super(id_usuario, nombre, contraseña, "Administrador");
    }

    public int getId_admi() {
        return id_admi;
    }

    public void setId_admi(int id_admi) {
        this.id_admi = id_admi;
    }

    public String getPermisos() {
        return permisos;
    }

    public void setPermisos(String permisos) {
        this.permisos = permisos;
    }

    @Override
    public void mostrarPerfil() {
        System.out.println("Cliente: " + nombre);
    }
}
