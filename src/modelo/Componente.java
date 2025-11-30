package modelo;

public abstract class Componente implements Utilidad {

    protected int idComponente;
    protected double precio;
    protected String nombre;
    protected String tipo;

    // constructor que mantiene compatibilidad con las subclases existentes
    public Componente(int idComponente, String nombre, double precio) {
        this.idComponente = idComponente;
        this.nombre = nombre;
        this.precio = precio;
        // tipo queda null si no se pasa las subclases pueden setearlo o usar super(..., tipo)
    }

    // Constructor que permite especificar el tipo desde el padre
    public Componente(int idComponente, String nombre, double precio, String tipo) {
        this.idComponente = idComponente;
        this.nombre = nombre;
        this.precio = precio;
        this.tipo = tipo;
    }

    public Componente() {
    }

    public int getIdComponente() {
        return idComponente;
    }

    public void setIdComponente(int idComponente) {
        this.idComponente = idComponente;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public abstract String obtenerDetalles();

    public abstract String getInfoFormateada();

    @Override
    public abstract String mostrarUtilidad();
}
