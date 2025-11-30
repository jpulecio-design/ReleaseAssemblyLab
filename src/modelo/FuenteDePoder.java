package modelo;

import Utilidades.GestorFuentePoderJSON;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class FuenteDePoder extends Componente {

    private String tipoModularidad;
    private String certificacion;
    private String potenciaW;
    private String voltajeEntrada;

    public FuenteDePoder(String tipoModularidad, String certificacion, String potenciaW, String voltajeEntrada,
            int idComponente, String nombre, double precio) {
        super(idComponente, nombre, precio, "Fuente de Poder"); // aqui se agrega el tipo
        this.tipoModularidad = tipoModularidad;
        this.certificacion = certificacion;
        this.potenciaW = potenciaW;
        this.voltajeEntrada = voltajeEntrada;
    }

    public FuenteDePoder() {
        super();
        this.tipo = "Fuente de Poder";
    }

    public String getTipoModularidad() {
        return tipoModularidad;
    }

    public void setTipoModularidad(String tipoModularidad) {
        this.tipoModularidad = tipoModularidad;
    }

    public String getCertificacion() {
        return certificacion;
    }

    public void setCertificacion(String certificacion) {
        this.certificacion = certificacion;
    }

    public String getPotenciaW() {
        return potenciaW;
    }

    public void setPotenciaW(String potenciaW) {
        this.potenciaW = potenciaW;
    }

    public String getVoltajeEntrada() {
        return voltajeEntrada;
    }

    public void setVoltajeEntrada(String voltajeEntrada) {
        this.voltajeEntrada = voltajeEntrada;
    }

    public static void crearFuente(
            JTextField txt_IdFuentePoder,
            JComboBox<String> comboBox_NombreFuentePoder,
            JComboBox<String> comboBox_PrecioFuentePoder,
            JComboBox<String> combo_tipoModularidad,
            JComboBox<String> combo_Certificacion,
            JComboBox<String> combo_PotenciaW,
            JComboBox<String> combo_voltajeEntrada) {

        String nombreSeleccionado = (String) comboBox_NombreFuentePoder.getSelectedItem();
        double precioSeleccionado = Double.parseDouble((String) comboBox_PrecioFuentePoder.getSelectedItem());
        String tipoModularidadSeleccionado = (String) combo_tipoModularidad.getSelectedItem();
        String certificacionSeleccionado = (String) combo_Certificacion.getSelectedItem();
        String potenciaWSeleccionado = (String) combo_PotenciaW.getSelectedItem();
        String voltajeEntradaSeleccionado = (String) combo_voltajeEntrada.getSelectedItem();

        int idGenerado = GestorFuentePoderJSON.obtenerProximoId();
        txt_IdFuentePoder.setText(String.valueOf(idGenerado));

        FuenteDePoder fuente = new FuenteDePoder(
                tipoModularidadSeleccionado, certificacionSeleccionado,
                potenciaWSeleccionado, voltajeEntradaSeleccionado,
                idGenerado, nombreSeleccionado, precioSeleccionado);

        GestorFuentePoderJSON.agregarFuentePoder(fuente);

        JOptionPane.showMessageDialog(null, "Fuente de poder registrada exitosamente con ID: " + idGenerado);
    }

    public static void modificarFuente(
            JTextField txt_usable5,
            JComboBox<String> comboBox_NombreFuentePoder,
            JComboBox<String> comboBox_PrecioFuentePoder,
            JComboBox<String> combo_tipoModularidad,
            JComboBox<String> combo_Certificacion,
            JComboBox<String> combo_PotenciaW,
            JComboBox<String> combo_voltajeEntrada) {

        try {
            if (txt_usable5.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor ingresa un ID en txt_usable para modificar o crear.");
                return;
            }

            int idBuscado = Integer.parseInt(txt_usable5.getText().trim());
            ArrayList<FuenteDePoder> lista = GestorFuentePoderJSON.cargarFuentesPoder();
            boolean encontrado = false;

            for (FuenteDePoder fuentedepoder : lista) {
                if (fuentedepoder.getIdComponente() == idBuscado) {
                    fuentedepoder.setNombre((String) comboBox_NombreFuentePoder.getSelectedItem());
                    fuentedepoder.setPrecio(Double.parseDouble((String) comboBox_PrecioFuentePoder.getSelectedItem()));
                    fuentedepoder.setTipoModularidad((String) combo_tipoModularidad.getSelectedItem());
                    fuentedepoder.setCertificacion((String) combo_Certificacion.getSelectedItem());
                    fuentedepoder.setPotenciaW((String) combo_PotenciaW.getSelectedItem());
                    fuentedepoder.setVoltajeEntrada((String) combo_voltajeEntrada.getSelectedItem());
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                GestorFuentePoderJSON.guardarFuentesPoder(lista);
                JOptionPane.showMessageDialog(null, "Fuente de poder modificada correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro una fuente de poder con ese ID en JSON.");
            }
            

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "El ID ingresado no es valido. Debe ser un numero entero.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al modificar la fuente de poder: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void eliminarFuente(JTextField txt_usable5, JTextArea areaFuentePoder) {
        try {
            int idEliminar = Integer.parseInt(txt_usable5.getText());
            ArrayList<FuenteDePoder> lista = GestorFuentePoderJSON.cargarFuentesPoder();
            boolean eliminado = lista.removeIf(fuentedepoder -> fuentedepoder.getIdComponente() == idEliminar);

            if (eliminado) {
                GestorFuentePoderJSON.guardarFuentesPoder(lista);
                JOptionPane.showMessageDialog(null, "Fuente de poder eliminada correctamente.");
                areaFuentePoder.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro una fuente de poder con ese ID.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID valido en txt_usable5.");
        }
    }

    public static void consultarFuente(
            JTextField txt_usable5,
            JTextField txt_IdFuentePoder,
            JComboBox<String> comboBox_NombreFuentePoder,
            JComboBox<String> comboBox_PrecioFuentePoder,
            JComboBox<String> combo_tipoModularidad,
            JComboBox<String> combo_Certificacion,
            JComboBox<String> combo_PotenciaW,
            JComboBox<String> combo_voltajeEntrada,
            JTextArea areaFuentePoder) {

        try {
            int idBuscado = Integer.parseInt(txt_usable5.getText().trim());
            ArrayList<FuenteDePoder> lista = GestorFuentePoderJSON.cargarFuentesPoder();

            for (FuenteDePoder fuentedepoder : lista) {
                if (fuentedepoder.getIdComponente() == idBuscado) {
                    txt_IdFuentePoder.setText(String.valueOf(fuentedepoder.getIdComponente()));
                    comboBox_NombreFuentePoder.setSelectedItem(fuentedepoder.getNombre());
                    comboBox_PrecioFuentePoder.setSelectedItem(String.valueOf(fuentedepoder.getPrecio()));
                    combo_tipoModularidad.setSelectedItem(fuentedepoder.getTipoModularidad());
                    combo_Certificacion.setSelectedItem(fuentedepoder.getCertificacion());
                    combo_PotenciaW.setSelectedItem(fuentedepoder.getPotenciaW());
                    combo_voltajeEntrada.setSelectedItem(fuentedepoder.getVoltajeEntrada());

                    areaFuentePoder.setText("Informacion de la Fuente de Poder\n\n");
                    areaFuentePoder.append(fuentedepoder.getInfoFormateada());
                    areaFuentePoder.append(fuentedepoder.obtenerDetalles() + "\n");
                    JOptionPane.showMessageDialog(null, "Fuente de poder encontrada y cargada.");
                    return;
                }
            }
            JOptionPane.showMessageDialog(null, "No se encontro una fuente de poder con ese ID.");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID valido en txt_usable.");
        }
    }

    public static void imprimirFuente(JTextArea areaFuentePoder) {
        try {
            ArrayList<FuenteDePoder> lista = GestorFuentePoderJSON.cargarFuentesPoder();

            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay fuentes de poder registradas aún.");
                areaFuentePoder.setText("");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Lista de Todas las Fuentes de Poder Registradas:\n\n");

            for (FuenteDePoder fuente : lista) {
                sb.append(fuente.getInfoFormateada()).append("\n");
                sb.append(fuente.obtenerDetalles()).append("\n");
                sb.append("Descripción: ").append(fuente.mostrarUtilidad()).append("\n");
                sb.append("--------------------------------------------------\n\n");
            }

            areaFuentePoder.setText(sb.toString());
            JOptionPane.showMessageDialog(null, "Se imprimieron todas las fuentes de poder registradas correctamente.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al imprimir fuentes de poder: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void limpiarCampos(
            JTextField txt_IdFuentePoder,
            JTextField txt_usable5,
            JTextArea areaFuentePoder,
            JComboBox<String> comboBox_NombreFuentePoder,
            JComboBox<String> comboBox_PrecioFuentePoder,
            JComboBox<String> combo_tipoModularidad,
            JComboBox<String> combo_Certificacion,
            JComboBox<String> combo_PotenciaW,
            JComboBox<String> combo_voltajeEntrada) {

        txt_IdFuentePoder.setText("");
        txt_usable5.setText("");
        areaFuentePoder.setText("");
        comboBox_NombreFuentePoder.setSelectedIndex(0);
        comboBox_PrecioFuentePoder.setSelectedIndex(0);
        combo_tipoModularidad.setSelectedIndex(0);
        combo_Certificacion.setSelectedIndex(0);
        combo_PotenciaW.setSelectedIndex(0);
        combo_voltajeEntrada.setSelectedIndex(0);

        JOptionPane.showMessageDialog(null, "Campos limpiados correctamente.");
    }

    @Override
    public String mostrarUtilidad() {
        return "La fuente de poder convierte la energía eléctrica en voltajes adecuados y estables para todos los componentes del PC.";
    }

    @Override
    public String getInfoFormateada() {
        return """
               Datos de la Fuente de Poder
               ID producto: """ + getIdComponente() + "\n"
                + "Nombre: " + getNombre() + "\n"
                + "Potencia: " + getPotenciaW() + "\n"
                + "Modularidad: " + getTipoModularidad() + "\n"
                + "Certificación: " + getCertificacion() + "\n"
                + "Voltaje Entrada: " + getVoltajeEntrada() + "\n"
                + "Precio: $" + getPrecio() + "\n";
    }

    @Override
    public String obtenerDetalles() {
        return "Potencia: " + getPotenciaW()
                + " | Modularidad: " + getTipoModularidad()
                + " | Certificación: " + getCertificacion()
                + " | Voltaje Entrada: " + getVoltajeEntrada();
    }
}
