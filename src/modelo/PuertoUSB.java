package modelo;


 /*  Clase simple que representa un puerto USB Forma parte de la composición
  dentro de MotherBoard */
 
public class PuertoUSB {

    private String tipo;

    public PuertoUSB(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return tipo;
    }
}
