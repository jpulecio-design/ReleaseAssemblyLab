package modelo;

public class Cliente extends Usuario {

    private int id_cliente;
    private String contacto;

    public Cliente() {

    }

    public Cliente(int id_usuario, String nombre, String contraseña) {
        super(id_usuario, nombre, contraseña, "Cliente");
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    @Override
    public void mostrarPerfil() {
        System.out.println("Cliente: " + nombre);
    }
}
