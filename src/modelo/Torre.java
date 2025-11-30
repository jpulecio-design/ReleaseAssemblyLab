package modelo;

import Utilidades.GestorTorreJSON;

public class Torre extends Componente {

    private String tamañoVentilador;
    private String tamaño;
    private String material;
    private String numeroventilador;
    private String diseñoExterno;
    private String puertosFrontales;

    public Torre(int idComponente, String nombre, double precio, String tamañoVentilador, String tamaño,
            String material, String numeroventilador, String diseñoExterno, String puertosFrontales) {
        super(idComponente, nombre, precio, "Torre");
        this.tamañoVentilador = tamañoVentilador;
        this.tamaño = tamaño;
        this.material = material;
        this.numeroventilador = numeroventilador;
        this.diseñoExterno = diseñoExterno;
        this.puertosFrontales = puertosFrontales;
    }

    public Torre() {
        super();
        this.tipo = "Torre";
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getTamaño() {
        return tamaño;
    }

    public void setTamaño(String tamaño) {
        this.tamaño = tamaño;
    }

    public String getNumeroventilador() {
        return numeroventilador;
    }

    public void setNumeroventilador(String numeroventilador) {
        this.numeroventilador = numeroventilador;
    }

    public String getTamañoVentilador() {
        return tamañoVentilador;
    }

    public void setTamañoVentilador(String tamañoVentilador) {
        this.tamañoVentilador = tamañoVentilador;
    }

    public String getDiseñoExterno() {
        return diseñoExterno;
    }

    public void setDiseñoExterno(String diseñoExterno) {
        this.diseñoExterno = diseñoExterno;
    }

    public String getPuertosFrontales() {
        return puertosFrontales;
    }

    public void setPuertosFrontales(String puertosFrontales) {
        this.puertosFrontales = puertosFrontales;
    }

    public static void crearTorre(
            javax.swing.JTextField txt_IdTorre,
            javax.swing.JComboBox<String> comboBox_NombreTorre,
            javax.swing.JComboBox<String> comboBox_PrecioTorre,
            javax.swing.JComboBox<String> combo_tamanoVentilador,
            javax.swing.JComboBox<String> combo_tamañoTorre,
            javax.swing.JComboBox<String> combo_material,
            javax.swing.JComboBox<String> combo_numeroVentiladores,
            javax.swing.JComboBox<String> combo_diseno,
            javax.swing.JComboBox<String> combo_puertos
    ) {
        String nombreSeleccionado = (String) comboBox_NombreTorre.getSelectedItem();
        double precioSeleccionado = Double.parseDouble((String) comboBox_PrecioTorre.getSelectedItem());
        String tamañoVentiladorSeleccionado = (String) combo_tamanoVentilador.getSelectedItem();
        String tamañoSeleccionado = (String) combo_tamañoTorre.getSelectedItem();
        String materialSeleccionado = (String) combo_material.getSelectedItem();
        String numeroVentiladoresSeleccionado = (String) combo_numeroVentiladores.getSelectedItem();
        String diseñoSeleccionado = (String) combo_diseno.getSelectedItem();
        String puertosSeleccionados = (String) combo_puertos.getSelectedItem();

        int idGenerado = GestorTorreJSON.obtenerProximoId();
        txt_IdTorre.setText(String.valueOf(idGenerado));

        Torre torre = new Torre(idGenerado, nombreSeleccionado, precioSeleccionado,
                tamañoVentiladorSeleccionado, tamañoSeleccionado, materialSeleccionado,
                numeroVentiladoresSeleccionado, diseñoSeleccionado, puertosSeleccionados);

        GestorTorreJSON.agregarTorre(torre);
        javax.swing.JOptionPane.showMessageDialog(null, "Torre registrada exitosamente con ID: " + idGenerado);
    }

    public static void modificarTorre(
            javax.swing.JTextField txt_usable3,
            javax.swing.JTextField txt_IdTorre,
            javax.swing.JComboBox<String> comboBox_NombreTorre,
            javax.swing.JComboBox<String> comboBox_PrecioTorre,
            javax.swing.JComboBox<String> combo_tamanoVentilador,
            javax.swing.JComboBox<String> combo_tamañoTorre,
            javax.swing.JComboBox<String> combo_material,
            javax.swing.JComboBox<String> combo_numeroVentiladores,
            javax.swing.JComboBox<String> combo_diseno,
            javax.swing.JComboBox<String> combo_puertos
    ) {
        try {
            if (txt_usable3.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(null, "Por favor ingresa un ID en txt_usable3 para modificar o crear.");
                return;
            }

            int idBuscado = Integer.parseInt(txt_usable3.getText().trim());
            java.util.ArrayList<Torre> lista = GestorTorreJSON.cargarTorres();
            boolean encontrado = false;

            for (Torre torre : lista) {
                if (torre.getIdComponente() == idBuscado) {
                    torre.setNombre((String) comboBox_NombreTorre.getSelectedItem());
                    torre.setPrecio(Double.parseDouble((String) comboBox_PrecioTorre.getSelectedItem()));
                    torre.setTamañoVentilador((String) combo_tamanoVentilador.getSelectedItem());
                    torre.setTamaño((String) combo_tamañoTorre.getSelectedItem());
                    torre.setMaterial((String) combo_material.getSelectedItem());
                    torre.setNumeroventilador((String) combo_numeroVentiladores.getSelectedItem());
                    torre.setDiseñoExterno((String) combo_diseno.getSelectedItem());
                    torre.setPuertosFrontales((String) combo_puertos.getSelectedItem());
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                GestorTorreJSON.guardarTorres(lista);
                javax.swing.JOptionPane.showMessageDialog(null, "Torre modificada correctamente.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "No se encontró una Torre con ese ID en JSON.");
            }

        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "El ID ingresado en txt_usable3 no es válido. Debe ser un número entero.");
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error al modificar la Torre: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void limpiarTorre(
            javax.swing.JTextField txt_IdTorre,
            javax.swing.JTextField txt_usable3,
            javax.swing.JTextArea areaTorre,
            javax.swing.JComboBox<String> comboBox_NombreTorre,
            javax.swing.JComboBox<String> comboBox_PrecioTorre,
            javax.swing.JComboBox<String> combo_tamanoVentilador,
            javax.swing.JComboBox<String> combo_tamañoTorre,
            javax.swing.JComboBox<String> combo_material,
            javax.swing.JComboBox<String> combo_numeroVentiladores,
            javax.swing.JComboBox<String> combo_diseno,
            javax.swing.JComboBox<String> combo_puertos
    ) {
        txt_IdTorre.setText("");
        txt_usable3.setText("");
        areaTorre.setText("");

        comboBox_NombreTorre.setSelectedIndex(0);
        comboBox_PrecioTorre.setSelectedIndex(0);
        combo_tamanoVentilador.setSelectedIndex(0);
        combo_tamañoTorre.setSelectedIndex(0);
        combo_material.setSelectedIndex(0);
        combo_numeroVentiladores.setSelectedIndex(0);
        combo_diseno.setSelectedIndex(0);
        combo_puertos.setSelectedIndex(0);

        javax.swing.JOptionPane.showMessageDialog(null, "Campos limpiados correctamente.");
    }

    public static void eliminarTorre(javax.swing.JTextField txt_usable3, javax.swing.JTextArea areaTorre) {
        try {
            int idEliminar = Integer.parseInt(txt_usable3.getText());
            java.util.ArrayList<Torre> lista = GestorTorreJSON.cargarTorres();
            boolean eliminado = lista.removeIf(p -> p.getIdComponente() == idEliminar);

            if (eliminado) {
                GestorTorreJSON.guardarTorres(lista);
                javax.swing.JOptionPane.showMessageDialog(null, "Torre eliminada correctamente.");
                areaTorre.setText("");
            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "No se encontró una Torre con ese ID.");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Ingresa un ID válido en txt_usable3.");
        }
    }

    public static void imprimirTorre(javax.swing.JTextArea areaTorre) {
        try {
            java.util.ArrayList<Torre> lista = GestorTorreJSON.cargarTorres();

            if (lista.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(null, "No hay torres registradas aún.");
                areaTorre.setText("");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Lista de Todas las Torres Registradas:\n\n");

            for (Torre torre : lista) {
                sb.append(torre.getInfoFormateada()).append("\n");
                sb.append(torre.obtenerDetalles()).append("\n");
                sb.append("Descripción: ").append(torre.mostrarUtilidad()).append("\n");
                sb.append("--------------------------------------------------\n\n");
            }

            areaTorre.setText(sb.toString());
            javax.swing.JOptionPane.showMessageDialog(null, "Se imprimieron todas las torres registradas correctamente.");

        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error al imprimir torres: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void consultarTorre(
            javax.swing.JTextField txt_usable3,
            javax.swing.JTextField txt_IdTorre,
            javax.swing.JTextArea areaTorre,
            javax.swing.JComboBox<String> comboBox_NombreTorre,
            javax.swing.JComboBox<String> comboBox_PrecioTorre,
            javax.swing.JComboBox<String> combo_tamanoVentilador,
            javax.swing.JComboBox<String> combo_tamañoTorre,
            javax.swing.JComboBox<String> combo_material,
            javax.swing.JComboBox<String> combo_numeroVentiladores,
            javax.swing.JComboBox<String> combo_diseno,
            javax.swing.JComboBox<String> combo_puertos
    ) {
        try {
            int idBuscado = Integer.parseInt(txt_usable3.getText().trim());
            java.util.ArrayList<Torre> lista = GestorTorreJSON.cargarTorres();

            for (Torre torre : lista) {
                if (torre.getIdComponente() == idBuscado) {
                    txt_IdTorre.setText(String.valueOf(torre.getIdComponente()));
                    comboBox_NombreTorre.setSelectedItem(torre.getNombre());
                    comboBox_PrecioTorre.setSelectedItem(String.valueOf(torre.getPrecio()));
                    combo_tamanoVentilador.setSelectedItem(torre.getTamañoVentilador());
                    combo_tamañoTorre.setSelectedItem(torre.getTamaño());
                    combo_material.setSelectedItem(torre.getMaterial());
                    combo_numeroVentiladores.setSelectedItem(torre.getNumeroventilador());
                    combo_diseno.setSelectedItem(torre.getDiseñoExterno());
                    combo_puertos.setSelectedItem(torre.getPuertosFrontales());

                    areaTorre.setText("");
                    areaTorre.append("Información de la Torre\n");
                    areaTorre.append(torre.getInfoFormateada() + "\n");
                    areaTorre.append(torre.obtenerDetalles() + "\n");

                    javax.swing.JOptionPane.showMessageDialog(null, "Torre encontrada y cargada.");
                    return;
                }
            }

            javax.swing.JOptionPane.showMessageDialog(null, "No se encontró una Torre con ese ID.");
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Ingresa un ID válido en txt_usable3.");
        }
    }

    @Override
    public String mostrarUtilidad() {
        return "Protege y organiza los componentes del PC, además de facilitar la ventilación y estética del equipo.";
    }

    @Override
    public String getInfoFormateada() {
        return """
               Datos de la Torre
               ID producto: """ + getIdComponente() + "\n"
                + "Nombre: " + getNombre() + "\n"
                + "Precio: $" + getPrecio() + "\n"
                + "Material: " + material + "\n"
                + "Tamaño: " + tamaño + "\n"
                + "Ventiladores: " + numeroventilador + " (" + tamañoVentilador + ")\n"
                + "Diseño Externo: " + diseñoExterno + "\n"
                + "Puertos Frontales: " + puertosFrontales + "\n";
    }

    @Override
    public String obtenerDetalles() {
        return "Material: " + material
                + " | Tamaño: " + tamaño
                + " | Ventiladores: " + numeroventilador
                + " (" + tamañoVentilador + ")"
                + " | Diseño: " + diseñoExterno
                + " | Puertos Frontales: " + puertosFrontales;
    }
}
