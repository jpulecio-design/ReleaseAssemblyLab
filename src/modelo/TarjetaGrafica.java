package modelo;

import Utilidades.GestorTarjetaGraficaJSON;
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

public class TarjetaGrafica extends Componente {

    private String memoria;
    private String tipoMemoria;
    private String velocidadReloj;
    private String consumoEnergetico;

    public TarjetaGrafica(int idComponente, String nombre, double precio, String memoria, String tipoMemoria, String velocidadReloj, String consumoEnergetico) {
        super(idComponente, nombre, precio, "Tarjeta Gráfica");
        this.memoria = memoria;
        this.tipoMemoria = tipoMemoria;
        this.velocidadReloj = velocidadReloj;
        this.consumoEnergetico = consumoEnergetico;
    }

    public TarjetaGrafica() {
        super();
        this.tipo = "Tarjeta Gráfica";
    }

    public String getMemoria() {
        return memoria;
    }

    public void setMemoria(String memoria) {
        this.memoria = memoria;
    }

    public String getTipoMemoria() {
        return tipoMemoria;
    }

    public void setTipoMemoria(String tipoMemoria) {
        this.tipoMemoria = tipoMemoria;
    }

    public String getVelocidadReloj() {
        return velocidadReloj;
    }

    public void setVelocidadReloj(String velocidadReloj) {
        this.velocidadReloj = velocidadReloj;
    }

    public String getConsumoEnergetico() {
        return consumoEnergetico;
    }

    public void setConsumoEnergetico(String consumoEnergetico) {
        this.consumoEnergetico = consumoEnergetico;
    }

    public static void crearTarjetaGrafica(
            JTextField txt_IdTarjetaGrafica,
            JComboBox<String> comboBox_NombreTarjetaGrafica,
            JComboBox<String> comboBox_PrecioTarjetaGrafica,
            JComboBox<String> combo_memoria,
            JComboBox<String> combo_TipoMemoria,
            JComboBox<String> combo_velocidadReloj,
            JComboBox<String> combo_consumoEnergetico
    ) {
        String nombre = (String) comboBox_NombreTarjetaGrafica.getSelectedItem();
        double precio = Double.parseDouble((String) comboBox_PrecioTarjetaGrafica.getSelectedItem());
        String memoria = (String) combo_memoria.getSelectedItem();
        String tipoMemoria = (String) combo_TipoMemoria.getSelectedItem();
        String velocidadReloj = (String) combo_velocidadReloj.getSelectedItem();
        String consumoEnergetico = (String) combo_consumoEnergetico.getSelectedItem();

        int id = GestorTarjetaGraficaJSON.obtenerProximoId();
        txt_IdTarjetaGrafica.setText(String.valueOf(id));

        TarjetaGrafica tarjeta = new TarjetaGrafica(id, nombre, precio, memoria, tipoMemoria, velocidadReloj, consumoEnergetico);
        GestorTarjetaGraficaJSON.agregarTarjetaGrafica(tarjeta);

        JOptionPane.showMessageDialog(null, "Tarjeta gráfica registrada exitosamente con ID: " + id);
    }

    public static void modificarTarjetaGrafica(
            JTextField txt_usable2,
            JTextField txt_IdTarjetaGrafica,
            JComboBox<String> comboBox_NombreTarjetaGrafica,
            JComboBox<String> comboBox_PrecioTarjetaGrafica,
            JComboBox<String> combo_memoria,
            JComboBox<String> combo_TipoMemoria,
            JComboBox<String> combo_velocidadReloj,
            JComboBox<String> combo_consumoEnergetico
    ) {
        try {
            if (txt_usable2.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Por favor ingresa un ID en txt_usable2 para modificar o crear.");
                return;
            }

            int idBuscado = Integer.parseInt(txt_usable2.getText().trim());
            ArrayList<TarjetaGrafica> lista = GestorTarjetaGraficaJSON.cargarTarjetasGraficas();
            boolean encontrado = false;

            for (TarjetaGrafica t : lista) {
                if (t.getIdComponente() == idBuscado) {
                    t.setNombre((String) comboBox_NombreTarjetaGrafica.getSelectedItem());
                    t.setPrecio(Double.parseDouble((String) comboBox_PrecioTarjetaGrafica.getSelectedItem()));
                    t.setMemoria((String) combo_memoria.getSelectedItem());
                    t.setTipoMemoria((String) combo_TipoMemoria.getSelectedItem());
                    t.setVelocidadReloj((String) combo_velocidadReloj.getSelectedItem());
                    t.setConsumoEnergetico((String) combo_consumoEnergetico.getSelectedItem());
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                GestorTarjetaGraficaJSON.guardarTarjetasGraficas(lista);
                JOptionPane.showMessageDialog(null, "Tarjeta grafica modificada correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontro una Tarjeta grafica con ese ID en JSON.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al modificar Tarjeta gráfica: " + ex.getMessage());
        }
    }
    public static void eliminarTarjetaGrafica(JTextField txt_usable2, JTextArea areaTarjetaGrafica) {
        try {
            int id = Integer.parseInt(txt_usable2.getText());
            ArrayList<TarjetaGrafica> lista = GestorTarjetaGraficaJSON.cargarTarjetasGraficas();
            boolean eliminado = lista.removeIf(t -> t.getIdComponente() == id);

            if (eliminado) {
                GestorTarjetaGraficaJSON.guardarTarjetasGraficas(lista);
                JOptionPane.showMessageDialog(null, "Tarjeta gráfica eliminada correctamente.");
                areaTarjetaGrafica.setText("");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró una Tarjeta gráfica con ese ID.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID válido en txt_usable2.");
        }
    }
    public static void consultarTarjetaGrafica(
            JTextField txt_usable2,
            JTextField txt_IdTarjetaGrafica,
            JTextArea areaTarjetaGrafica,
            JComboBox<String> comboBox_NombreTarjetaGrafica,
            JComboBox<String> comboBox_PrecioTarjetaGrafica,
            JComboBox<String> combo_memoria,
            JComboBox<String> combo_TipoMemoria,
            JComboBox<String> combo_velocidadReloj,
            JComboBox<String> combo_consumoEnergetico
    ) {
        try {
            int id = Integer.parseInt(txt_usable2.getText().trim());
            ArrayList<TarjetaGrafica> lista = GestorTarjetaGraficaJSON.cargarTarjetasGraficas();

            for (TarjetaGrafica t : lista) {
                if (t.getIdComponente() == id) {
                    txt_IdTarjetaGrafica.setText(String.valueOf(t.getIdComponente()));
                    comboBox_NombreTarjetaGrafica.setSelectedItem(t.getNombre());
                    comboBox_PrecioTarjetaGrafica.setSelectedItem(String.valueOf(t.getPrecio()));
                    combo_memoria.setSelectedItem(t.getMemoria());
                    combo_TipoMemoria.setSelectedItem(t.getTipoMemoria());
                    combo_velocidadReloj.setSelectedItem(t.getVelocidadReloj());
                    combo_consumoEnergetico.setSelectedItem(t.getConsumoEnergetico());

                    areaTarjetaGrafica.setText("");
                    areaTarjetaGrafica.append("Información de Tarjeta Gráfica\n\n");
                    areaTarjetaGrafica.append(t.getInfoFormateada() + "\n");
                    areaTarjetaGrafica.append(t.obtenerDetalles() + "\n");

                    JOptionPane.showMessageDialog(null, "Tarjeta gráfica encontrada y cargada.");
                    return;
                }
            }

            JOptionPane.showMessageDialog(null, "No se encontró una Tarjeta gráfica con ese ID.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID válido en txt_usable2.");
        }
    }
    public static void imprimirTarjetaGrafica(JTextArea areaTarjetaGrafica) {
        try {
            ArrayList<TarjetaGrafica> lista = GestorTarjetaGraficaJSON.cargarTarjetasGraficas();

            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay tarjetas gráficas registradas aún.");
                areaTarjetaGrafica.setText("");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Lista de Todas las Tarjetas Gráficas Registradas:\n\n");

            for (TarjetaGrafica tarjeta : lista) {
                sb.append(tarjeta.getInfoFormateada()).append("\n");
                sb.append(tarjeta.obtenerDetalles()).append("\n");
                sb.append("Descripción: ").append(tarjeta.mostrarUtilidad()).append("\n");
                sb.append("--------------------------------------------------\n\n");
            }

            areaTarjetaGrafica.setText(sb.toString());
            JOptionPane.showMessageDialog(null, "Se imprimieron todas las tarjetas gráficas registradas correctamente.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error al imprimir tarjetas gráficas: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
    public static void limpiarTarjetaGrafica(
            JTextField txt_IdTarjetaGrafica,
            JTextField txt_usable2,
            JTextArea areaTarjetaGrafica,
            JComboBox<String> comboBox_NombreTarjetaGrafica,
            JComboBox<String> comboBox_PrecioTarjetaGrafica,
            JComboBox<String> combo_memoria,
            JComboBox<String> combo_TipoMemoria,
            JComboBox<String> combo_velocidadReloj,
            JComboBox<String> combo_consumoEnergetico
    ) {
        txt_IdTarjetaGrafica.setText("");
        txt_usable2.setText("");
        areaTarjetaGrafica.setText("");

        comboBox_NombreTarjetaGrafica.setSelectedIndex(0);
        comboBox_PrecioTarjetaGrafica.setSelectedIndex(0);
        combo_memoria.setSelectedIndex(0);
        combo_TipoMemoria.setSelectedIndex(0);
        combo_velocidadReloj.setSelectedIndex(0);
        combo_consumoEnergetico.setSelectedIndex(0);

        JOptionPane.showMessageDialog(null, "Campos limpiados correctamente.");
    }





    @Override
    public String mostrarUtilidad() {
        return "Procesa y renderiza gráficos, aliviando la carga del procesador y permitiendo videojuegos, diseño 3D y tareas intensivas.";
    }

    @Override
    public String getInfoFormateada() {
        return """
               Datos de la Tarjeta Gráfica
               ID producto: """ + getIdComponente() + "\n"
                + "Nombre: " + getNombre() + "\n"
                + "Precio: " + getPrecio() + "\n"
                + "Memoria: " + getMemoria() + "\n"
                + "Tipo de Memoria: " + getTipoMemoria() + "\n"
                + "Velocidad de Reloj: " + getVelocidadReloj() + "\n"
                + "Consumo Energético: " + getConsumoEnergetico() + " W\n";
    }

    @Override
    public String obtenerDetalles() {
        return "Memoria: " + getMemoria()
                + " | Tipo: " + getTipoMemoria()
                + " | Velocidad: " + getVelocidadReloj()
                + " | Consumo: " + getConsumoEnergetico() + " W";
    }
}
