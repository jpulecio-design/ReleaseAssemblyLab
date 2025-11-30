package modelo;

import Utilidades.GestorDiscoDuroJSON;
import java.awt.Component;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class DiscoDuro extends Componente {

    private String tipoDisco;
    private String interfaz;
    private String velocidadLectura;
    private String velocidadEscritura;
    private String capacidadGB;

    public DiscoDuro(int idComponente, String nombre, double precio, String tipoDisco, String interfaz,
            String velocidadLectura, String velocidadEscritura, String capacidadGB) {
        super(idComponente, nombre, precio, "Disco Duro");
        this.tipoDisco = tipoDisco;
        this.interfaz = interfaz;
        this.velocidadLectura = velocidadLectura;
        this.velocidadEscritura = velocidadEscritura;
        this.capacidadGB = capacidadGB;
    }

    public DiscoDuro() {
        super(); // llamado al constructor vacio del padre
        this.tipo = "Disco Duro";
    }

    public String getCapacidadGB() {
        return capacidadGB;
    }

    public void setCapacidadGB(String capacidadGB) {
        this.capacidadGB = capacidadGB;
    }

    @Override
    public String getTipo() {
        return tipo;
    }

    public String getInterfaz() {
        return interfaz;
    }

    public void setInterfaz(String interfaz) {
        this.interfaz = interfaz;
    }

    public String getVelocidadLectura() {
        return velocidadLectura;
    }

    public void setVelocidadLectura(String velocidadLectura) {
        this.velocidadLectura = velocidadLectura;
    }

    public String getVelocidadEscritura() {
        return velocidadEscritura;
    }

    public void setVelocidadEscritura(String velocidadEscritura) {
        this.velocidadEscritura = velocidadEscritura;
    }

    @Override
    public String mostrarUtilidad() {
        return "El disco duro almacena de forma permanente el sistema operativo, programas y archivos del usuario.";
    }

    public static void crearDiscoDuro(JTextField txt_IdDiscoDuro, JComboBox<String> comboBox_NombreDiscoDuro,
            JComboBox<String> comboBox_PrecioDiscoDuro,
            JComboBox<String> combo_tipo,
            JComboBox<String> comboBox_InterfazDiscoDuro,
            JComboBox<String> combo_velLecturaDiscoDuro,
            JComboBox<String> combo_Escritura,
            JComboBox<String> comboBox_AlmacenamientoDiscoDuro,
            Component parent) {  //recibe los componentes del gui para leer sus valores

        String nombreSeleccionado = (String) comboBox_NombreDiscoDuro.getSelectedItem();  //lee los valores puestos en las cajas
        double precioSeleccionado = Double.parseDouble((String) comboBox_PrecioDiscoDuro.getSelectedItem());
        String tipoSeleccionado = (String) combo_tipo.getSelectedItem();
        String interfazSeleccionado = (String) comboBox_InterfazDiscoDuro.getSelectedItem();
        String veloLectura = (String) combo_velLecturaDiscoDuro.getSelectedItem();
        String veloEscritura = (String) combo_Escritura.getSelectedItem();
        String capacidadAlmacenamiento = (String) comboBox_AlmacenamientoDiscoDuro.getSelectedItem();

        int idGenerado = GestorDiscoDuroJSON.obtenerProximoId();    //genera un id unico
        txt_IdDiscoDuro.setText(String.valueOf(idGenerado));        //lo muestra en un campo de texto

                //se instancia el discoduro y se guarda en el JSON
        DiscoDuro disco = new DiscoDuro(idGenerado, nombreSeleccionado, precioSeleccionado,
                tipoSeleccionado, interfazSeleccionado, veloLectura, veloEscritura, capacidadAlmacenamiento);

        GestorDiscoDuroJSON.agregarDiscoDuro(disco);
        JOptionPane.showMessageDialog(parent, "Disco duro registrado exitosamente con ID: " + idGenerado);
    }

    public static void modificarDiscoDuro(JTextField txt_usable1,
            JComboBox<String> comboBox_NombreDiscoDuro,
            JComboBox<String> comboBox_PrecioDiscoDuro,
            JComboBox<String> combo_tipo,
            JComboBox<String> comboBox_InterfazDiscoDuro,
            JComboBox<String> combo_velLecturaDiscoDuro,
            JComboBox<String> combo_Escritura,
            JComboBox<String> comboBox_AlmacenamientoDiscoDuro,
            Component parent) {   //el protagonista es el txtid usable

        try {
            if (txt_usable1.getText().trim().isEmpty()) {  //si esta vacio y se clickea manda un mensaje
                JOptionPane.showMessageDialog(parent, "Por favor ingresa un ID en txt_usable para modificar o crear.");
                return;
            }

            int idBuscado = Integer.parseInt(txt_usable1.getText().trim());   //carga la lista y busca el disco por id
            ArrayList<DiscoDuro> lista = GestorDiscoDuroJSON.cargarDiscosDuros();
            boolean encontrado = false;

            for (DiscoDuro discoduro : lista) {   
                if (discoduro.getIdComponente() == idBuscado) { //si lo encuentra actualiza sus datos
                        //actualiza el objetos con datos recien ingresados
                    discoduro.setNombre((String) comboBox_NombreDiscoDuro.getSelectedItem());
                    discoduro.setPrecio(Double.parseDouble((String) comboBox_PrecioDiscoDuro.getSelectedItem()));
                    discoduro.setTipo((String) combo_tipo.getSelectedItem());
                    discoduro.setInterfaz((String) comboBox_InterfazDiscoDuro.getSelectedItem());
                    discoduro.setVelocidadLectura((String) combo_velLecturaDiscoDuro.getSelectedItem());
                    discoduro.setVelocidadEscritura((String) combo_Escritura.getSelectedItem());
                    discoduro.setCapacidadGB((String) comboBox_AlmacenamientoDiscoDuro.getSelectedItem());

                    encontrado = true;    //si lo encuentra actualiza sus datos
                    break;
                }
            }

            if (encontrado) {
                GestorDiscoDuroJSON.guardarDiscosDuros(lista);
                JOptionPane.showMessageDialog(parent, "Disco duro modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(parent, "No se encontro un disco duro con ese ID en JSON.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(parent, "El ID ingresado en txt_usable no es válido. Debe ser un número entero.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(parent, "Error al modificar el disco duro: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void eliminarDiscoDuro(JTextField txt_usable1, JTextArea areaDiscoDuro, Component parent) {
        try {   //usa remove if para eliminar el objeto segun su id digitado
            int idEliminar = Integer.parseInt(txt_usable1.getText());
            ArrayList<DiscoDuro> lista = GestorDiscoDuroJSON.cargarDiscosDuros();
            boolean eliminado = lista.removeIf(discoduro -> discoduro.getIdComponente() == idEliminar);

            if (eliminado) {
                GestorDiscoDuroJSON.guardarDiscosDuros(lista);
                JOptionPane.showMessageDialog(parent, "Disco duro eliminado correctamente.");
                areaDiscoDuro.setText("");
            } else {
                JOptionPane.showMessageDialog(parent, "No se encontró un disco duro con ese ID.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(parent, "Ingresa un ID válido en txt_usable1.");
        }
    }

    public static void consultarDiscoDuro(JTextField txt_usable1, JTextField txt_IdDiscoDuro,
            JComboBox<String> comboBox_NombreDiscoDuro,
            JComboBox<String> comboBox_PrecioDiscoDuro,
            JComboBox<String> combo_tipo,
            JComboBox<String> comboBox_InterfazDiscoDuro,
            JComboBox<String> comboBox_AlmacenamientoDiscoDuro,
            JComboBox<String> combo_velLecturaDiscoDuro,
            JComboBox<String> combo_Escritura,
            JTextArea areaDiscoDuro,
            Component parent) {    //busca disco por id y rellena todos los campos con sus datos

        try {
            int idBuscado = Integer.parseInt(txt_usable1.getText().trim());
            ArrayList<DiscoDuro> lista = GestorDiscoDuroJSON.cargarDiscosDuros();

            for (DiscoDuro discoduro : lista) {  //usa un for each
                if (discoduro.getIdComponente() == idBuscado) {
                    txt_IdDiscoDuro.setText(String.valueOf(discoduro.getIdComponente()));
                    comboBox_NombreDiscoDuro.setSelectedItem(discoduro.getNombre());
                    comboBox_PrecioDiscoDuro.setSelectedItem(String.valueOf(discoduro.getPrecio()));
                    combo_tipo.setSelectedItem(String.valueOf(discoduro.getTipo()));
                    comboBox_InterfazDiscoDuro.setSelectedItem(String.valueOf(discoduro.getInterfaz()));
                    comboBox_AlmacenamientoDiscoDuro.setSelectedItem(String.valueOf(discoduro.getCapacidadGB()));
                    combo_velLecturaDiscoDuro.setSelectedItem(String.valueOf(discoduro.getVelocidadLectura()));
                    combo_Escritura.setSelectedItem(String.valueOf(discoduro.getVelocidadEscritura()));
                        //MUESTRA LA INFO COMPLETA EN UN AREA de texto
                    areaDiscoDuro.setText("");
                    areaDiscoDuro.append(" Información del Disco Duro\n");
                    areaDiscoDuro.append(discoduro.getInfoFormateada() + "\n");
                    areaDiscoDuro.append(discoduro.obtenerDetalles() + "\n");
                        
                    JOptionPane.showMessageDialog(parent, "Disco duro encontrado y cargado.");
                    return;
                }
            }
            JOptionPane.showMessageDialog(parent, "No se encontro un disco duro con ese ID.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(parent, "Ingresa un ID valido en txt_usable.");
        }
    }

    public static void imprimirDiscoDuro(JTextArea areaDiscoDuro, Component parent) {
        try {
            ArrayList<DiscoDuro> lista = GestorDiscoDuroJSON.cargarDiscosDuros();

            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(parent, "No hay discos duros registrados aún.");
                areaDiscoDuro.setText("");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Lista de Todos los Discos Duros Registrados:\n\n");

            for (DiscoDuro disco : lista) {
                sb.append(disco.getInfoFormateada()).append("\n");
                sb.append(disco.obtenerDetalles()).append("\n");
                sb.append("Descripción: ").append(disco.mostrarUtilidad()).append("\n");
                sb.append("--------------------------------------------------\n\n");
            }

            areaDiscoDuro.setText(sb.toString());
            JOptionPane.showMessageDialog(parent, "Se imprimieron todos los discos duros registrados correctamente.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(parent, "Error al imprimir discos duros: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void limpiarCampos(JTextField txt_IdDiscoDuro, JTextField txt_usable1, JTextArea areaDiscoDuro,
            JComboBox<String> comboBox_NombreDiscoDuro, JComboBox<String> comboBox_PrecioDiscoDuro,
            JComboBox<String> combo_tipo, JComboBox<String> comboBox_InterfazDiscoDuro,
            JComboBox<String> combo_velLecturaDiscoDuro, JComboBox<String> combo_Escritura,
            JComboBox<String> comboBox_AlmacenamientoDiscoDuro, Component parent) {

        txt_IdDiscoDuro.setText("");
        txt_usable1.setText("");
        areaDiscoDuro.setText("");
        // Restablece todos los combos al primer elemento
        comboBox_NombreDiscoDuro.setSelectedIndex(0);
        comboBox_PrecioDiscoDuro.setSelectedIndex(0);
        combo_tipo.setSelectedIndex(0);
        comboBox_InterfazDiscoDuro.setSelectedIndex(0);
        combo_velLecturaDiscoDuro.setSelectedIndex(0);
        combo_Escritura.setSelectedIndex(0);
        comboBox_AlmacenamientoDiscoDuro.setSelectedIndex(0);

        JOptionPane.showMessageDialog(parent, "Campos limpiados correctamente.");
    }

    @Override
    public String getInfoFormateada() {
        return """
               Datos del Disco Duro
               ID producto: """ + getIdComponente() + "\n"
                + "Nombre: " + getNombre() + "\n"
                + "Capacidad: " + getCapacidadGB() + "\n"
                + "Tipo: " + getTipo() + "\n"
                + "Interfaz: " + getInterfaz() + "\n"
                + "Velocidad Lectura: " + getVelocidadLectura() + "\n"
                + "Velocidad Escritura: " + getVelocidadEscritura() + "\n"
                + "Precio: $" + getPrecio() + "\n";
    }

    @Override
    public String obtenerDetalles() {
        return "Capacidad: " + getCapacidadGB()
                + " | Tipo: " + getTipo()
                + " | Velocidad de Lectura: " + getVelocidadLectura()
                + " | Velocidad de Escritura: " + getVelocidadEscritura()
                + " | Interfaz: " + getInterfaz();
    }
}
