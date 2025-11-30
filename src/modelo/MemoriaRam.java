package modelo;

import Utilidades.GestorRAMJSON;
import java.awt.Component;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class MemoriaRam extends Componente {

    private String tipoMemoriaRam;
    private String capacidadGB;
    private String velocidadMHz;
    private String voltaje;

    public MemoriaRam(int idComponente, String nombre, double precio,
            String tipoMemoriaRam, String capacidadGB,
            String velocidadMHz, String voltaje) {
        super(idComponente, nombre, precio, "Memoria RAM"); // tipo agregado
        this.tipoMemoriaRam = tipoMemoriaRam;
        this.capacidadGB = capacidadGB;
        this.velocidadMHz = velocidadMHz;
        this.voltaje = voltaje;
    }

    public MemoriaRam() {
        super();
        this.tipo = "Memoria RAM";  
    }

    public String getTipoMemoriaRam() {
        return tipoMemoriaRam;
    }

    public void setTipoMemoriaRam(String tipoMemoriaRam) {
        this.tipoMemoriaRam = tipoMemoriaRam;
    }

    public String getCapacidadGB() {
        return capacidadGB;
    }

    public void setCapacidadGB(String capacidadGB) {
        this.capacidadGB = capacidadGB;
    }

    public String getVelocidadMHz() {
        return velocidadMHz;
    }

    public void setVelocidadMHz(String velocidadMHz) {
        this.velocidadMHz = velocidadMHz;
    }

    public String getVoltaje() {
        return voltaje;
    }

    public void setVoltaje(String voltaje) {
        this.voltaje = voltaje;
    }


// Metodo crear RAM

    public static void crearMemoriaRam(JTextField txt_IdRAM,
            JTextField txt_usable4,
            JTextArea areaRAM,
            JComboBox<String> comboBox_NombreRAM,
            JComboBox<String> comboBox_PrecioRAM,
            JComboBox<String> combo_tipoMemoriaRam,
            JComboBox<String> combo_capacidad,
            JComboBox<String> combo_velocidadMHz,
            JComboBox<String> combo_voltaje,
            Component parent) {
        try {
            String nombre = (String) comboBox_NombreRAM.getSelectedItem();
            double precio = Double.parseDouble((String) comboBox_PrecioRAM.getSelectedItem());
            String tipo = (String) combo_tipoMemoriaRam.getSelectedItem();
            String capacidad = (String) combo_capacidad.getSelectedItem();
            String velocidad = (String) combo_velocidadMHz.getSelectedItem();
            String voltaje = (String) combo_voltaje.getSelectedItem();

            int id = GestorRAMJSON.obtenerProximoId();
            txt_IdRAM.setText(String.valueOf(id));

            MemoriaRam nueva = new MemoriaRam(id, nombre, precio, tipo, capacidad, velocidad, voltaje);
            GestorRAMJSON.agregarRAM(nueva);

            areaRAM.setText("");
            areaRAM.append(" Memoria RAM creada correctamente:\n\n");
            areaRAM.append(nueva.getInfoFormateada());
            areaRAM.append(nueva.obtenerDetalles());

            JOptionPane.showMessageDialog(parent, "Memoria RAM registrada con ID: " + id);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Error al crear la memoria RAM: " + e.getMessage());
        }
    }

    public static void modificarMemoriaRam(JTextField txt_usable4,
            JTextArea areaRAM,
            JComboBox<String> comboBox_NombreRAM,
            JComboBox<String> comboBox_PrecioRAM,
            JComboBox<String> combo_tipoMemoriaRam,
            JComboBox<String> combo_capacidad,
            JComboBox<String> combo_velocidadMHz,
            JComboBox<String> combo_voltaje,
            Component parent) {
        try {
            if (txt_usable4.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(parent, "Por favor ingresa un ID para modificar.");
                return;
            }

            int idBuscado = Integer.parseInt(txt_usable4.getText().trim());
            ArrayList<MemoriaRam> lista = GestorRAMJSON.cargarRAM();
            boolean encontrado = false;

            for (MemoriaRam ram : lista) {
                if (ram.getIdComponente() == idBuscado) {
                    ram.setNombre((String) comboBox_NombreRAM.getSelectedItem());
                    ram.setPrecio(Double.parseDouble((String) comboBox_PrecioRAM.getSelectedItem()));
                    ram.setTipoMemoriaRam((String) combo_tipoMemoriaRam.getSelectedItem());
                    ram.setCapacidadGB((String) combo_capacidad.getSelectedItem());
                    ram.setVelocidadMHz((String) combo_velocidadMHz.getSelectedItem());
                    ram.setVoltaje((String) combo_voltaje.getSelectedItem());
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                GestorRAMJSON.guardarRAM(lista);
                JOptionPane.showMessageDialog(parent, "Memoria RAM modificada correctamente.");
            } else {
                JOptionPane.showMessageDialog(parent, "No se encontró una RAM con ese ID.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(parent, "Error al modificar: " + ex.getMessage());
        }
    }

    public static void eliminarMemoriaRam(JTextField txt_usable4, JTextArea areaRAM, Component parent) {
        try {
            int idEliminar = Integer.parseInt(txt_usable4.getText().trim());
            ArrayList<MemoriaRam> lista = GestorRAMJSON.cargarRAM();

            boolean eliminado = lista.removeIf(ram -> ram.getIdComponente() == idEliminar);

            if (eliminado) {
                GestorRAMJSON.guardarRAM(lista);
                areaRAM.setText("");
                JOptionPane.showMessageDialog(parent, "Memoria RAM eliminada correctamente.");
            } else {
                JOptionPane.showMessageDialog(parent, "No se encontró una memoria RAM con ese ID.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Error al eliminar la memoria RAM: " + e.getMessage());
        }
    }

    public static void consultarMemoriaRam(JTextField txt_usable4,
            JTextField txt_IdRAM,
            JTextArea areaRAM,
            JComboBox<String> comboBox_NombreRAM,
            JComboBox<String> comboBox_PrecioRAM,
            JComboBox<String> combo_tipoMemoriaRam,
            JComboBox<String> combo_capacidad,
            JComboBox<String> combo_velocidadMHz,
            JComboBox<String> combo_voltaje,
            Component parent) {
        try {
            int idBuscado = Integer.parseInt(txt_usable4.getText().trim());
            ArrayList<MemoriaRam> lista = GestorRAMJSON.cargarRAM();

            for (MemoriaRam ram : lista) {
                if (ram.getIdComponente() == idBuscado) {
                    txt_IdRAM.setText(String.valueOf(ram.getIdComponente()));
                    comboBox_NombreRAM.setSelectedItem(ram.getNombre());
                    comboBox_PrecioRAM.setSelectedItem(String.valueOf(ram.getPrecio()));
                    combo_tipoMemoriaRam.setSelectedItem(ram.getTipoMemoriaRam());
                    combo_capacidad.setSelectedItem(ram.getCapacidadGB());
                    combo_velocidadMHz.setSelectedItem(ram.getVelocidadMHz());
                    combo_voltaje.setSelectedItem(ram.getVoltaje());

                    areaRAM.setText("");
                    areaRAM.append(" Información de la Memoria RAM\n\n");
                    areaRAM.append(ram.getInfoFormateada());
                    areaRAM.append(ram.obtenerDetalles());
                    return;
                }
            }

            JOptionPane.showMessageDialog(parent, "No se encontró una memoria RAM con ese ID.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Error al consultar la memoria RAM: " + e.getMessage());
        }
    }

    public static void imprimirMemoriaRam(JTextArea areaRAM, Component parent) {
        try {
            ArrayList<MemoriaRam> lista = GestorRAMJSON.cargarRAM();

            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(parent, "No hay memorias RAM registradas aún.");
                areaRAM.setText("");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Lista de Todas las Memorias RAM Registradas:\n\n");

            for (MemoriaRam ram : lista) {
                sb.append(ram.getInfoFormateada()).append("\n");
                sb.append(ram.obtenerDetalles()).append("\n");
                sb.append("Descripción: ").append(ram.mostrarUtilidad()).append("\n");
                sb.append("--------------------------------------------------\n\n");
            }

            areaRAM.setText(sb.toString());
            JOptionPane.showMessageDialog(parent, "Se imprimieron todas las memorias RAM registradas correctamente.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(parent, "Error al imprimir memorias RAM: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void limpiarCampos(JTextField txt_IdRAM,
            JTextField txt_usable4,
            JTextArea areaRAM,
            JComboBox<String> comboBox_NombreRAM,
            JComboBox<String> comboBox_PrecioRAM,
            JComboBox<String> combo_tipoMemoriaRam,
            JComboBox<String> combo_capacidad,
            JComboBox<String> combo_velocidadMHz,
            JComboBox<String> combo_voltaje,
            Component parent) {

        txt_IdRAM.setText("");
        txt_usable4.setText("");
        areaRAM.setText("");

        comboBox_NombreRAM.setSelectedIndex(0);
        comboBox_PrecioRAM.setSelectedIndex(0);
        combo_tipoMemoriaRam.setSelectedIndex(0);
        combo_capacidad.setSelectedIndex(0);
        combo_velocidadMHz.setSelectedIndex(0);
        combo_voltaje.setSelectedIndex(0);

        JOptionPane.showMessageDialog(parent, " Campos limpiados correctamente.");
    }

    @Override
    public String mostrarUtilidad() {
        return "La memoria RAM almacena datos temporales y permite un acceso rápido para que el procesador ejecute programas eficientemente.";
    }

    @Override
    public String getInfoFormateada() {
        return """
               Datos de la Memoria RAM
               ID producto: """ + getIdComponente() + "\n"
                + "Nombre: " + getNombre() + "\n"
                + "Precio: $" + getPrecio() + "\n";
    }

    @Override
    public String obtenerDetalles() {
        return "Capacidad: " + capacidadGB
                + " GB | Tipo: " + tipoMemoriaRam
                + " | Velocidad: " + velocidadMHz + " MHz"
                + " | Voltaje: " + voltaje;
    }
}
