package modelo;

import Utilidades.GestorMotherBoardJSON;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa la placa base del sistema. Relación de COMPOSICIÓN con la clase
 * PuertoUSB <<composicion>>
 */
public class MotherBoard extends Componente {

    private List<PuertoUSB> puertos;
    private String chipset;
    private String socket;
    private String ranurasRAM;
    private String ranurasExpansion;
    private int cantidadPuertosUSB;
    private String tieneHDMI;

    public MotherBoard(int idComponente, String nombre, double precio,
            String chipset, String socket, String ranurasRAM,
            String ranurasExpansion, int cantidadPuertosUSB, String tieneHDMI) {
        super(idComponente, nombre, precio, "MotherBoard"); //  tipo agregado
        this.chipset = chipset;
        this.socket = socket;
        this.ranurasRAM = ranurasRAM;
        this.ranurasExpansion = ranurasExpansion;
        this.cantidadPuertosUSB = cantidadPuertosUSB;
        this.tieneHDMI = tieneHDMI;
        inicializarPuertos();
    }

    public MotherBoard() {
        super();
        this.tipo = "MotherBoard"; //  asegura el tipo
        this.puertos = new ArrayList<>();
    }

    private void inicializarPuertos() {
        this.puertos = new ArrayList<>();
        for (int i = 0; i < cantidadPuertosUSB; i++) {
            puertos.add(new PuertoUSB("USB 3.0"));
        }
    }

    public List<PuertoUSB> getPuertos() {
        return new ArrayList<>(this.puertos);
    }

    public void setPuertos(List<PuertoUSB> puertos) {
        this.puertos = (puertos != null) ? new ArrayList<>(puertos) : new ArrayList<>();
        this.cantidadPuertosUSB = this.puertos.size();
    }

    public String getChipset() {
        return chipset;
    }

    public void setChipset(String chipset) {
        this.chipset = chipset;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    public String getRanurasRAM() {
        return ranurasRAM;
    }

    public void setRanurasRAM(String ranurasRAM) {
        this.ranurasRAM = ranurasRAM;
    }

    public String getRanurasExpansion() {
        return ranurasExpansion;
    }

    public void setRanurasExpansion(String ranurasExpansion) {
        this.ranurasExpansion = ranurasExpansion;
    }

    public int getCantidadPuertosUSB() {
        return this.cantidadPuertosUSB;
    }

    public void setCantidadPuertosUSB(int cantidadPuertosUSB) {
        this.cantidadPuertosUSB = cantidadPuertosUSB;
        inicializarPuertos();
    }

    public String isTieneHDMI() {
        return tieneHDMI;
    }

    public void setTieneHDMI(String tieneHDMI) {
        this.tieneHDMI = tieneHDMI;
    }

    @Override
    public String mostrarUtilidad() {
        return "Conecta y permite la comunicacion entre todos los componentes del PC.";
    }

    @Override
    public String obtenerDetalles() {
        return "Chipset: " + chipset
                + " | Socket: " + socket
                + " | Ranuras RAM: " + ranurasRAM
                + " | Ranuras Expansión: " + ranurasExpansion
                + " | Puertos USB: " + cantidadPuertosUSB
                + " | HDMI: " + tieneHDMI;
    }

    public static void crearMotherBoard(
            javax.swing.JTextField txt_IdMotherBoard,
            javax.swing.JComboBox<String> comboBox_NombreMotherBoard,
            javax.swing.JComboBox<String> comboBox_PrecioMotherBoard,
            javax.swing.JComboBox<String> combo_chipset,
            javax.swing.JComboBox<String> combo_socket,
            javax.swing.JComboBox<String> combo_ranurasRam,
            javax.swing.JComboBox<String> combo_ranurasExpansion,
            javax.swing.JComboBox<String> combo_canPuertosUSB,
            javax.swing.JComboBox<String> combo_hdmi) {

        String nombreSeleccionado = (String) comboBox_NombreMotherBoard.getSelectedItem();
        double precioSeleccionado = Double.parseDouble((String) comboBox_PrecioMotherBoard.getSelectedItem());
        String chipsetSeleccionado = (String) combo_chipset.getSelectedItem();
        String socketSeleccionado = (String) combo_socket.getSelectedItem();
        String ranurasRamSeleccionado = (String) combo_ranurasRam.getSelectedItem();
        String ranurasExpansionSeleccionado = (String) combo_ranurasExpansion.getSelectedItem();
        int cantidadPuertosUSB = Integer.parseInt((String) combo_canPuertosUSB.getSelectedItem());
        String tieneHDMI = (String) combo_hdmi.getSelectedItem();

        int idGenerado = GestorMotherBoardJSON.obtenerProximoId();
        txt_IdMotherBoard.setText(String.valueOf(idGenerado));

        MotherBoard motherboard = new MotherBoard(idGenerado, nombreSeleccionado, precioSeleccionado,
                chipsetSeleccionado, socketSeleccionado, ranurasRamSeleccionado, ranurasExpansionSeleccionado,
                cantidadPuertosUSB, tieneHDMI);

        GestorMotherBoardJSON.agregarMotherBoard(motherboard);
        javax.swing.JOptionPane.showMessageDialog(null, "MotherBoard registrada exitosamente con ID: " + idGenerado);
    }

    public static void modificarMotherBoard(
            javax.swing.JTextField txt_usable6,
            javax.swing.JComboBox<String> comboBox_NombreMotherBoard,
            javax.swing.JComboBox<String> comboBox_PrecioMotherBoard,
            javax.swing.JComboBox<String> combo_chipset,
            javax.swing.JComboBox<String> combo_socket,
            javax.swing.JComboBox<String> combo_ranurasRam,
            javax.swing.JComboBox<String> combo_ranurasExpansion,
            javax.swing.JComboBox<String> combo_canPuertosUSB,
            javax.swing.JComboBox<String> combo_hdmi) {

        try {
            if (txt_usable6.getText().trim().isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(null, "Por favor ingresa un ID en txt_usable6.");
                return;
            }

            int idBuscado = Integer.parseInt(txt_usable6.getText().trim());
            ArrayList<MotherBoard> lista = GestorMotherBoardJSON.cargarMotherBoards();
            boolean encontrado = false;

            for (MotherBoard motherboard : lista) {
                if (motherboard.getIdComponente() == idBuscado) {
                    motherboard.setNombre((String) comboBox_NombreMotherBoard.getSelectedItem());
                    motherboard.setPrecio(Double.parseDouble((String) comboBox_PrecioMotherBoard.getSelectedItem()));
                    motherboard.setChipset((String) combo_chipset.getSelectedItem());
                    motherboard.setSocket((String) combo_socket.getSelectedItem());
                    motherboard.setRanurasRAM((String) combo_ranurasRam.getSelectedItem());
                    motherboard.setRanurasExpansion((String) combo_ranurasExpansion.getSelectedItem());
                    motherboard.setCantidadPuertosUSB(Integer.parseInt((String) combo_canPuertosUSB.getSelectedItem()));
                    motherboard.setTieneHDMI((String) combo_hdmi.getSelectedItem());
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                GestorMotherBoardJSON.guardarMotherBoards(lista);
                javax.swing.JOptionPane.showMessageDialog(null, "MotherBoard modificada correctamente.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "No se encontró una MotherBoard con ese ID en JSON.");
            }

        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "El ID ingresado no es válido.");
        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error al modificar: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void eliminarMotherBoard(javax.swing.JTextField txt_usable6) {
        try {
            int idEliminar = Integer.parseInt(txt_usable6.getText());
            ArrayList<MotherBoard> lista = GestorMotherBoardJSON.cargarMotherBoards();
            boolean eliminado = lista.removeIf(motherboard -> motherboard.getIdComponente() == idEliminar);

            if (eliminado) {
                GestorMotherBoardJSON.guardarMotherBoards(lista);
                javax.swing.JOptionPane.showMessageDialog(null, "MotherBoard eliminada correctamente.");
            } else {
                javax.swing.JOptionPane.showMessageDialog(null, "No se encontró una MotherBoard con ese ID.");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(null, "Ingresa un ID válido en txt_usable6.");
        }
    }

    public static void imprimirMotherBoard(javax.swing.JTextArea areaMotherBoard) {
        try {
            ArrayList<MotherBoard> lista = GestorMotherBoardJSON.cargarMotherBoards();

            if (lista.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(null, "No hay MotherBoards registradas aún.");
                areaMotherBoard.setText("");
                return;
            }

            StringBuilder sb = new StringBuilder();
            sb.append("Lista de Todas las MotherBoards Registradas:\n\n");

            for (MotherBoard motherboard : lista) {
                sb.append(motherboard.getInfoFormateada()).append("\n");
                sb.append(motherboard.obtenerDetalles()).append("\n");
                sb.append("Descripción: ").append(motherboard.mostrarUtilidad()).append("\n");
                sb.append("--------------------------------------------------\n\n");
            }

            areaMotherBoard.setText(sb.toString());
            javax.swing.JOptionPane.showMessageDialog(null, "Se imprimieron todas las MotherBoards registradas correctamente.");

        } catch (Exception ex) {
            javax.swing.JOptionPane.showMessageDialog(null, "Error al imprimir MotherBoards: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    public static void limpiarCampos(
            javax.swing.JTextField txt_IdMotherBoard,
            javax.swing.JTextField txt_usable6,
            javax.swing.JTextArea areaMotherBoard,
            javax.swing.JComboBox<String> comboBox_NombreMotherBoard,
            javax.swing.JComboBox<String> comboBox_PrecioMotherBoard,
            javax.swing.JComboBox<String> combo_chipset,
            javax.swing.JComboBox<String> combo_socket,
            javax.swing.JComboBox<String> combo_ranurasRam,
            javax.swing.JComboBox<String> combo_ranurasExpansion,
            javax.swing.JComboBox<String> combo_canPuertosUSB,
            javax.swing.JComboBox<String> combo_hdmi) {

        txt_IdMotherBoard.setText("");
        txt_usable6.setText("");
        areaMotherBoard.setText("");
        comboBox_NombreMotherBoard.setSelectedIndex(0);
        comboBox_PrecioMotherBoard.setSelectedIndex(0);
        combo_chipset.setSelectedIndex(0);
        combo_socket.setSelectedIndex(0);
        combo_ranurasRam.setSelectedIndex(0);
        combo_ranurasExpansion.setSelectedIndex(0);
        combo_canPuertosUSB.setSelectedIndex(0);
        combo_hdmi.setSelectedIndex(0);

        javax.swing.JOptionPane.showMessageDialog(null, "Campos limpiados correctamente.");
    }

    public static void consultarMotherBoard(
            javax.swing.JTextField txt_IdMotherBoard,
            javax.swing.JComboBox<String> comboBox_NombreMotherBoard,
            javax.swing.JComboBox<String> comboBox_PrecioMotherBoard,
            javax.swing.JComboBox<String> combo_chipset,
            javax.swing.JComboBox<String> combo_socket,
            javax.swing.JComboBox<String> combo_ranurasRam,
            javax.swing.JComboBox<String> combo_ranurasExpansion,
            javax.swing.JComboBox<String> combo_canPuertosUSB,
            javax.swing.JComboBox<String> combo_hdmi,
            javax.swing.JTextField txt_usable6,
            javax.swing.JTextArea areaMotherBoard,
            javax.swing.JFrame frame,
            MotherBoard motherboard) {

        try {
            int idBuscado = Integer.parseInt(txt_usable6.getText().trim());
            ArrayList<MotherBoard> lista = GestorMotherBoardJSON.cargarMotherBoards();

            for (MotherBoard m : lista) {
                if (m.getIdComponente() == idBuscado) {
                    motherboard = m;

                    txt_IdMotherBoard.setText(String.valueOf(m.getIdComponente()));
                    comboBox_NombreMotherBoard.setSelectedItem(m.getNombre());
                    comboBox_PrecioMotherBoard.setSelectedItem(String.valueOf(m.getPrecio()));
                    combo_chipset.setSelectedItem(String.valueOf(m.getChipset()));
                    combo_socket.setSelectedItem(String.valueOf(m.getSocket()));
                    combo_ranurasRam.setSelectedItem(String.valueOf(m.getRanurasRAM()));
                    combo_ranurasExpansion.setSelectedItem(String.valueOf(m.getRanurasExpansion()));
                    combo_canPuertosUSB.setSelectedItem(String.valueOf(m.getCantidadPuertosUSB()));
                    combo_hdmi.setSelectedItem(String.valueOf(m.isTieneHDMI()));

                    areaMotherBoard.setText("");
                    areaMotherBoard.append("Información de la MotherBoard\n");
                    areaMotherBoard.append(m.getInfoFormateada() + "\n");
                    areaMotherBoard.append(m.obtenerDetalles() + "\n");

                    javax.swing.JOptionPane.showMessageDialog(frame, "Fuente de poder encontrada y cargada.");
                    return;
                }
            }

            javax.swing.JOptionPane.showMessageDialog(frame, "No se encontró una motherboard con ese ID.");

        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(frame, "Ingresa un ID válido en txt_usable.");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(frame, "Error al consultar la motherboard: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return super.toString() + " | Chipset: " + chipset + " | Puertos USB: " + puertos.size();
    }

    @Override
    public String getInfoFormateada() {
        return """
               Datos de la MotherBoard
               ID producto: """ + getIdComponente() + "\n"
                + "Nombre: " + getNombre() + "\n"
                + "Precio: $" + getPrecio() + "\n";
    }
}
