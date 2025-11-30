package modelo;

import Utilidades.GestorProcesadoresJSON;
import java.awt.Component;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class Procesador extends Componente {

    private String velocidadGHz;
    private String nucleos;
    private String hilos;
    private String consumoEnergetico;

    public Procesador(int idComponente, String nombre, double precio, String velocidadGHz, String nucleos, String hilos, String consumoEnergetico) {
        super(idComponente, nombre, precio, "Procesador");
        this.velocidadGHz = velocidadGHz;
        this.nucleos = nucleos;
        this.hilos = hilos;
        this.consumoEnergetico = consumoEnergetico;
    }

    public Procesador() {
        super();
        this.tipo = "Procesador";
    }

    public String getVelocidadGHz() {
        return velocidadGHz;
    }

    public void setVelocidadGHz(String velocidadGHz) {
        this.velocidadGHz = velocidadGHz;
    }

    public String getNucleos() {
        return nucleos;
    }

    public void setNucleos(String nucleos) {
        this.nucleos = nucleos;
    }

    public String getHilos() {
        return hilos;
    }

    public void setHilos(String hilos) {
        this.hilos = hilos;
    }

    public String getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public void setConsumoEnergetico(String consumoEnergetico) {
        this.consumoEnergetico = consumoEnergetico;
    }

    public static void crearProcesador(JComboBox<String> comboBox_NombreComponente,
            JComboBox<String> comboBox_PrecioComponente,
            JComboBox<String> comboBox_VelocidadComponente,
            JComboBox<String> comboBox_NucleosComponente,
            JComboBox<String> combo_hilos,
            JComboBox<String> combo_ConsumoEnergetico,
            JTextField txt_IdComponente) {

        String nombreSeleccionado = (String) comboBox_NombreComponente.getSelectedItem();
        double precioSeleccionado = Double.parseDouble((String) comboBox_PrecioComponente.getSelectedItem());
        String velocidadSeleccionado = (String) comboBox_VelocidadComponente.getSelectedItem();
        String nucleosSeleccionado = (String) comboBox_NucleosComponente.getSelectedItem();
        String hilosSeleccionados = (String) combo_hilos.getSelectedItem();
        String consumoEnergeticoSeleccionado = (String) combo_ConsumoEnergetico.getSelectedItem();

        int idGenerado = GestorProcesadoresJSON.obtenerProximoId();
        txt_IdComponente.setText(String.valueOf(idGenerado));

        Procesador procesador = new Procesador(idGenerado, nombreSeleccionado, precioSeleccionado,
                velocidadSeleccionado, nucleosSeleccionado, hilosSeleccionados, consumoEnergeticoSeleccionado);

        GestorProcesadoresJSON.agregarProcesador(procesador);
        JOptionPane.showMessageDialog(null, "Procesador registrado exitosamente con ID: " + idGenerado);
    }

    public static void modificarProcesador(JTextField txt_usable,
            JComboBox<String> comboBox_NombreComponente,
            JComboBox<String> comboBox_PrecioComponente,
            JComboBox<String> comboBox_VelocidadComponente,
            JComboBox<String> comboBox_NucleosComponente,
            JComboBox<String> combo_hilos,
            JComboBox<String> combo_ConsumoEnergetico) {

        try {
            if (txt_usable.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor ingresa un ID en txt_usable para modificar o crear.");
                return;
            }

            int idBuscado = Integer.parseInt(txt_usable.getText().trim());
            ArrayList<Procesador> lista = GestorProcesadoresJSON.cargarProcesadores();
            boolean encontrado = false;

            for (Procesador procesador : lista) {
                if (procesador.getIdComponente() == idBuscado) {
                    procesador.setNombre((String) comboBox_NombreComponente.getSelectedItem());
                    procesador.setPrecio(Double.parseDouble((String) comboBox_PrecioComponente.getSelectedItem()));
                    procesador.setVelocidadGHz((String) comboBox_VelocidadComponente.getSelectedItem());
                    procesador.setNucleos((String) comboBox_NucleosComponente.getSelectedItem());
                    procesador.setHilos((String) combo_hilos.getSelectedItem());
                    procesador.setConsumoEnergetico((String) combo_ConsumoEnergetico.getSelectedItem());

                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                GestorProcesadoresJSON.guardarProcesadores(lista);
                JOptionPane.showMessageDialog(null, "Procesador modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró un procesador con ese ID en JSON.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "El ID ingresado en txt_usable no es válido. Debe ser un número entero.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al modificar el procesador: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void consultarProcesador(JTextField txt_usable,
            JTextField txt_IdComponente,
            JTextArea areaProcesador,
            JComboBox<String> comboBox_NombreComponente,
            JComboBox<String> comboBox_PrecioComponente,
            JComboBox<String> comboBox_VelocidadComponente,
            JComboBox<String> comboBox_NucleosComponente,
            JComboBox<String> combo_hilos,
            JComboBox<String> combo_ConsumoEnergetico) {

        try {
            int idBuscado = Integer.parseInt(txt_usable.getText().trim());
            ArrayList<Procesador> lista = GestorProcesadoresJSON.cargarProcesadores();

            for (Procesador procesador : lista) {
                if (procesador.getIdComponente() == idBuscado) {
                    txt_IdComponente.setText(String.valueOf(procesador.getIdComponente()));
                    comboBox_NombreComponente.setSelectedItem(procesador.getNombre());
                    comboBox_PrecioComponente.setSelectedItem(String.valueOf(procesador.getPrecio()));
                    comboBox_VelocidadComponente.setSelectedItem(String.valueOf(procesador.getVelocidadGHz()));
                    comboBox_NucleosComponente.setSelectedItem(String.valueOf(procesador.getNucleos()));

                    areaProcesador.setText("");
                    areaProcesador.append(" Información del Procesador\n");
                    areaProcesador.append(procesador.getInfoFormateada() + "\n");
                    areaProcesador.append(procesador.obtenerDetalles() + "\n");

                    JOptionPane.showMessageDialog(null, "Procesador encontrado y cargado.");
                    return;
                }
            }

            JOptionPane.showMessageDialog(null, "No se encontró un procesador con ese ID.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID válido en txt_usable.");
        }
    }

    public static void imprimirProcesador(JTextArea areaProcesador) {
        try {
            ArrayList<Procesador> lista = GestorProcesadoresJSON.cargarProcesadores();

            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay procesadores registrados aún.");
                areaProcesador.setText("");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Lista de Todos los Procesadores Registrados:\n\n");

            for (Procesador procesador : lista) {
                sb.append(procesador.getInfoFormateada()).append("\n");
                sb.append(procesador.obtenerDetalles()).append("\n");
                sb.append("Descripción: ").append(procesador.mostrarUtilidad()).append("\n");
                sb.append("--------------------------------------------------\n\n");
            }

            areaProcesador.setText(sb.toString());
            JOptionPane.showMessageDialog(null, "Se imprimieron todos los procesadores registrados correctamente.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al imprimir procesadores: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void limpiarCampos(JTextField txt_IdComponente,
            JTextField txt_usable,
            JTextArea areaProcesador,
            JComboBox<String> comboBox_NombreComponente,
            JComboBox<String> comboBox_PrecioComponente,
            JComboBox<String> comboBox_VelocidadComponente,
            JComboBox<String> comboBox_NucleosComponente,
            JComboBox<String> combo_hilos,
            JComboBox<String> combo_ConsumoEnergetico) {

        txt_IdComponente.setText("");
        txt_usable.setText("");
        areaProcesador.setText("");

        comboBox_NombreComponente.setSelectedIndex(0);
        comboBox_PrecioComponente.setSelectedIndex(0);
        comboBox_VelocidadComponente.setSelectedIndex(0);
        comboBox_NucleosComponente.setSelectedIndex(0);
        combo_hilos.setSelectedIndex(0);
        combo_ConsumoEnergetico.setSelectedIndex(0);

        JOptionPane.showMessageDialog(null, "Campos limpiados correctamente.");
    }

    public static void eliminarProcesador(JTextField txt_usable, JTextArea areaProcesador, Component parent) {
        try {
            int idEliminar = Integer.parseInt(txt_usable.getText());
            ArrayList<Procesador> lista = GestorProcesadoresJSON.cargarProcesadores();
            boolean eliminado = lista.removeIf(procesador -> procesador.getIdComponente() == idEliminar);

            if (eliminado) {
                GestorProcesadoresJSON.guardarProcesadores(lista);
                JOptionPane.showMessageDialog(parent, "Procesador eliminado correctamente.");
                areaProcesador.setText("");
            } else {
                JOptionPane.showMessageDialog(parent, "No se encontró un procesador con ese ID.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(parent, "Ingresa un ID válido en txt_usable.");
        }
    }

    @Override
    public String getInfoFormateada() {
        return """
               Datos del Procesador
               ID producto: """ + getIdComponente() + "\n"
                + "Nombre: " + getNombre() + "\n"
                + "Precio: " + getPrecio() + "\n"
                + "Velocidad: " + getVelocidadGHz() + " GHz\n"
                + "Núcleos: " + getNucleos() + "\n"
                + "Hilos: " + getHilos() + "\n"
                + "Consumo: " + getConsumoEnergetico() + " W\n";
    }

    @Override
    public String mostrarUtilidad() {
        return "Es el componente encargado de interpretar y ejecutar instrucciones; coordina tareas y permite que los programas y el SO funcionen.";
    }

    @Override
    public String obtenerDetalles() {
        return "Velocidad: " + getVelocidadGHz() + " GHz | Núcleos: " + getNucleos()
                + " | Hilos: " + getHilos() + " | Consumo energético: " + getConsumoEnergetico() + " W";
    }
}
