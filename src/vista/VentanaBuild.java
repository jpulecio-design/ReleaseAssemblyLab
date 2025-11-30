package vista;

import Utilidades.*;
import modelo.*;
import javax.swing.JOptionPane;
import java.util.ArrayList;

public class VentanaBuild extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaBuild.class.getName());
    public Usuario usuarioActual;  //variable que guarda al usuario que ha iniciado sesion

    // Variables para componentes seleccionados
    public Procesador procesadorSeleccionado;
    public DiscoDuro discoDuroSeleccionado;
    public TarjetaGrafica tarjetaGraficaSeleccionada;
    public Torre torreSeleccionada;
    public MemoriaRam ramSeleccionada;
    public FuenteDePoder fuenteSeleccionada;
    public MotherBoard motherboardSeleccionada;

    public VentanaBuild() {
        initComponents();
        configurarModoInvitado();  //este metodo aplica las restricciones para invitados
    }

    public VentanaBuild(Usuario usuario) {
        initComponents();
        this.usuarioActual = usuario;       //guarda el usuario autenticado
        configurarModoAutenticado();        //habilita funciones para usuario autenticado
    }

    private void configurarModoInvitado() {
        JOptionPane.showMessageDialog(this,
                "Para guardar, modificar, eliminar o consultar builds, debes iniciar sesión.",
                "Acceso restringido",
                JOptionPane.INFORMATION_MESSAGE);   //muestra mi joption con el mensaje para iniciar sesion
        setResizable(false);
        setTitle("Editor Build");
        setLocationRelativeTo(null);  //centra la ventana
        usuarioActual = new Cliente(999, "Invitado", "");  //crea usuario temporal evitando asi que el actual sea vacio
        txt_IdBuild.setEditable(false);  //estos dos campos son unicamente de lectura
        txt_PrecioTotal.setEditable(false);
        cargarTodosLosCombos();    //llena los combos con los componentes disponibles
    }

    private void configurarModoAutenticado() {

        //habilita todos lo botones que estaban deshabilitados
        btn_CrearBuild.setEnabled(true);
        btn_Modificar.setEnabled(true);
        btn_Consultar.setEnabled(true);
        btn_Imprimir.setEnabled(true);
        btn_Limpiar.setEnabled(true);
        btn_Eliminar.setEnabled(true);

        setTitle("Editor Build - Sesión: " + usuarioActual.getNombre());  //cambia el nombre para mostrar que el usuario esta logueado

        txt_IdBuild.setEditable(false);
        txt_PrecioTotal.setEditable(false);
        cargarTodosLosCombos();
    }

    private void cargarTodosLosCombos() {
        // PROCESADORES
        ArrayList<Procesador> procesadores = GestorProcesadoresJSON.cargarProcesadores();
        combo_Procesador.removeAllItems();
        combo_Procesador.addItem("-- Seleccione --");
        for (Procesador p : procesadores) {
            combo_Procesador.addItem("ID:" + p.getIdComponente() + " | " + p.getNombre() + " | $" + p.getPrecio());
        }

        // MOTHERBOARDS
        ArrayList<MotherBoard> motherboards = GestorMotherBoardJSON.cargarMotherBoards();
        combo_MotherBoard.removeAllItems();
        combo_MotherBoard.addItem("-- Seleccione --");
        for (MotherBoard m : motherboards) {
            combo_MotherBoard.addItem("ID:" + m.getIdComponente() + " | " + m.getNombre() + " | $" + m.getPrecio());
        }

        // RAM
        ArrayList<MemoriaRam> rams = GestorRAMJSON.cargarRAM();
        combo_RAM.removeAllItems();
        combo_RAM.addItem("-- Seleccione --");
        for (MemoriaRam r : rams) {
            combo_RAM.addItem("ID:" + r.getIdComponente() + " | " + r.getNombre() + " | $" + r.getPrecio());
        }

        // DISCOS DUROS
        ArrayList<DiscoDuro> discos = GestorDiscoDuroJSON.cargarDiscosDuros();
        combo_DiscoDuro.removeAllItems();
        combo_DiscoDuro.addItem("-- Seleccione --");
        for (DiscoDuro d : discos) {
            combo_DiscoDuro.addItem("ID:" + d.getIdComponente() + " | " + d.getNombre() + " | $" + d.getPrecio());
        }

        // TARJETAS GRÁFICAS
        ArrayList<TarjetaGrafica> tarjetas = GestorTarjetaGraficaJSON.cargarTarjetasGraficas();
        combo_TarjetaGrafica.removeAllItems();
        combo_TarjetaGrafica.addItem("-- Seleccione --");
        for (TarjetaGrafica t : tarjetas) {
            combo_TarjetaGrafica.addItem("ID:" + t.getIdComponente() + " | " + t.getNombre() + " | $" + t.getPrecio());
        }

        // FUENTES DE PODER
        ArrayList<FuenteDePoder> fuentes = GestorFuentePoderJSON.cargarFuentesPoder();
        combo_FuentePoder.removeAllItems();
        combo_FuentePoder.addItem("-- Seleccione --");
        for (FuenteDePoder f : fuentes) {
            combo_FuentePoder.addItem("ID:" + f.getIdComponente() + " | " + f.getNombre() + " | $" + f.getPrecio());
        }

        // TORRES
        ArrayList<Torre> torres = GestorTorreJSON.cargarTorres();
        combo_Torre.removeAllItems();
        combo_Torre.addItem("-- Seleccione --");
        for (Torre t : torres) {
            combo_Torre.addItem("ID:" + t.getIdComponente() + " | " + t.getNombre() + " | $" + t.getPrecio());
        }

        // listeners para actualizar componentes seleccionados y precio
        combo_Procesador.addActionListener(e -> actualizarSeleccion());
        combo_MotherBoard.addActionListener(e -> actualizarSeleccion());
        combo_RAM.addActionListener(e -> actualizarSeleccion());
        combo_DiscoDuro.addActionListener(e -> actualizarSeleccion());
        combo_TarjetaGrafica.addActionListener(e -> actualizarSeleccion());
        combo_FuentePoder.addActionListener(e -> actualizarSeleccion());
        combo_Torre.addActionListener(e -> actualizarSeleccion());
    }

    // metodo auxiliar qu sirve para actualizar selección y precio total
    private void actualizarSeleccion() {
        String selProcesador = (String) combo_Procesador.getSelectedItem();
        String selMotherBoard = (String) combo_MotherBoard.getSelectedItem();
        String selRAM = (String) combo_RAM.getSelectedItem();
        String selDiscoDuro = (String) combo_DiscoDuro.getSelectedItem();
        String selTarjeta = (String) combo_TarjetaGrafica.getSelectedItem();
        String selFuente = (String) combo_FuentePoder.getSelectedItem();
        String selTorre = (String) combo_Torre.getSelectedItem();

        // Procesador
        if (selProcesador != null && !selProcesador.startsWith("--")) {
            int id = extraerIdDeTexto(selProcesador);
            for (Procesador p : GestorProcesadoresJSON.cargarProcesadores()) {
                if (p.getIdComponente() == id) {
                    procesadorSeleccionado = p;
                    break;
                }
            }
        } else {
            procesadorSeleccionado = null;
        }

        // MotherBoard
        if (selMotherBoard != null && !selMotherBoard.startsWith("--")) {
            int id = extraerIdDeTexto(selMotherBoard);
            for (MotherBoard m : GestorMotherBoardJSON.cargarMotherBoards()) {
                if (m.getIdComponente() == id) {
                    motherboardSeleccionada = m;
                    break;
                }
            }
        } else {
            motherboardSeleccionada = null;
        }

        // RAM
        if (selRAM != null && !selRAM.startsWith("--")) {
            int id = extraerIdDeTexto(selRAM);
            for (MemoriaRam r : GestorRAMJSON.cargarRAM()) {
                if (r.getIdComponente() == id) {
                    ramSeleccionada = r;
                    break;
                }
            }
        } else {
            ramSeleccionada = null;
        }

        // Disco Duro
        if (selDiscoDuro != null && !selDiscoDuro.startsWith("--")) {
            int id = extraerIdDeTexto(selDiscoDuro);
            for (DiscoDuro d : GestorDiscoDuroJSON.cargarDiscosDuros()) {
                if (d.getIdComponente() == id) {
                    discoDuroSeleccionado = d;
                    break;
                }
            }
        } else {
            discoDuroSeleccionado = null;
        }

        // Tarjeta Gráfica
        if (selTarjeta != null && !selTarjeta.startsWith("--")) {
            int id = extraerIdDeTexto(selTarjeta);
            for (TarjetaGrafica t : GestorTarjetaGraficaJSON.cargarTarjetasGraficas()) {
                if (t.getIdComponente() == id) {
                    tarjetaGraficaSeleccionada = t;
                    break;
                }
            }
        } else {
            tarjetaGraficaSeleccionada = null;
        }

        // Fuente de Poder
        if (selFuente != null && !selFuente.startsWith("--")) {
            int id = extraerIdDeTexto(selFuente);
            for (FuenteDePoder f : GestorFuentePoderJSON.cargarFuentesPoder()) {
                if (f.getIdComponente() == id) {
                    fuenteSeleccionada = f;
                    break;
                }
            }
        } else {
            fuenteSeleccionada = null;
        }

        // Torre
        if (selTorre != null && !selTorre.startsWith("--")) {
            int id = extraerIdDeTexto(selTorre);
            for (Torre t : GestorTorreJSON.cargarTorres()) {
                if (t.getIdComponente() == id) {
                    torreSeleccionada = t;
                    break;
                }
            }
        } else {
            torreSeleccionada = null;
        }

        // Calcular precio total
        double total = 0;
        if (procesadorSeleccionado != null) {
            total += procesadorSeleccionado.getPrecio();
        }
        if (motherboardSeleccionada != null) {
            total += motherboardSeleccionada.getPrecio();
        }
        if (ramSeleccionada != null) {
            total += ramSeleccionada.getPrecio();
        }
        if (discoDuroSeleccionado != null) {
            total += discoDuroSeleccionado.getPrecio();
        }
        if (tarjetaGraficaSeleccionada != null) {
            total += tarjetaGraficaSeleccionada.getPrecio();
        }
        if (fuenteSeleccionada != null) {
            total += fuenteSeleccionada.getPrecio();
        }
        if (torreSeleccionada != null) {
            total += torreSeleccionada.getPrecio();
        }

        txt_PrecioTotal.setText("$" + String.format("%.2f", total));
    }

    private int extraerIdDeTexto(String texto) {
        try {
            String idStr = texto.substring(texto.indexOf("ID:") + 3, texto.indexOf(" |"));
            return Integer.parseInt(idStr.trim());
        } catch (Exception e) {
            return -1;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel6 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        combo_Torre = new javax.swing.JComboBox<>();
        combo_MotherBoard = new javax.swing.JComboBox<>();
        combo_RAM = new javax.swing.JComboBox<>();
        combo_DiscoDuro = new javax.swing.JComboBox<>();
        combo_TarjetaGrafica = new javax.swing.JComboBox<>();
        combo_FuentePoder = new javax.swing.JComboBox<>();
        combo_Procesador = new javax.swing.JComboBox<>();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        btn_CrearBuild = new javax.swing.JButton();
        btn_Modificar = new javax.swing.JButton();
        txt_PrecioTotal = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txt_IdBuild = new javax.swing.JTextField();
        txt_NombreBuild = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        txt_BuscarId = new javax.swing.JTextField();
        btn_Consultar = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        areaBuild = new javax.swing.JTextArea();
        btn_Limpiar = new javax.swing.JButton();
        btn_Eliminar = new javax.swing.JButton();
        btn_Imprimir = new javax.swing.JButton();
        btn_CerrarPrograma1 = new javax.swing.JButton();
        btn_volverInicioSesion = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTabbedPane1.setBackground(new java.awt.Color(3, 79, 149));
        jTabbedPane1.setForeground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N

        jPanel6.setBackground(new java.awt.Color(3, 79, 149));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("Seleccion de componentes"));

        combo_Torre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_TorreActionPerformed(evt);
            }
        });

        jLabel20.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel20.setText("Torre:");

        jLabel21.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel21.setText("MotherBoard:");

        jLabel22.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel22.setText("RAM:");

        jLabel23.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel23.setText("Disco Duro: ");

        jLabel24.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel24.setText("Tarjeta Gráfica:");

        jLabel25.setBackground(new java.awt.Color(0, 0, 0));
        jLabel25.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel25.setText("Fuente de Poder:");

        jLabel26.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel26.setText("Procesador:");

        jLabel27.setText("Precio Total:");

        btn_CrearBuild.setText("Guardar");
        btn_CrearBuild.setEnabled(false);
        btn_CrearBuild.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_CrearBuildActionPerformed(evt);
            }
        });

        btn_Modificar.setText("Modificar");
        btn_Modificar.setEnabled(false);
        btn_Modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ModificarActionPerformed(evt);
            }
        });

        txt_PrecioTotal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_PrecioTotalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(combo_FuentePoder, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(combo_TarjetaGrafica, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(combo_Procesador, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(combo_DiscoDuro, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(combo_Torre, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(combo_MotherBoard, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(combo_RAM, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(187, 187, 187))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(btn_CrearBuild)
                .addGap(18, 18, 18)
                .addComponent(btn_Modificar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 214, Short.MAX_VALUE)
                .addComponent(jLabel27)
                .addGap(18, 18, 18)
                .addComponent(txt_PrecioTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(combo_Torre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(combo_MotherBoard, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(combo_RAM, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(combo_DiscoDuro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24)
                    .addComponent(combo_TarjetaGrafica, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(combo_FuentePoder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel26)
                    .addComponent(combo_Procesador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_CrearBuild)
                    .addComponent(btn_Modificar)
                    .addComponent(jLabel27)
                    .addComponent(txt_PrecioTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 80, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Registrar build"));

        jLabel9.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel9.setText("Nombre de la build:");

        jLabel10.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        jLabel10.setText("ID:");

        txt_IdBuild.setBackground(new java.awt.Color(239, 239, 239));
        txt_IdBuild.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        txt_IdBuild.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_IdBuildActionPerformed(evt);
            }
        });

        txt_NombreBuild.setBackground(new java.awt.Color(239, 239, 239));
        txt_NombreBuild.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_NombreBuild, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(69, 69, 69)
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_IdBuild, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10)
                    .addComponent(txt_IdBuild, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_NombreBuild, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Crear build", jPanel6);

        jPanel7.setBackground(new java.awt.Color(3, 79, 149));

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));

        jLabel28.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        jLabel28.setText("Buscar, Imprimir y Eliminar Build Por ID:");

        btn_Consultar.setBackground(new java.awt.Color(3, 79, 149));
        btn_Consultar.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btn_Consultar.setForeground(new java.awt.Color(255, 255, 255));
        btn_Consultar.setText("Consultar");
        btn_Consultar.setEnabled(false);
        btn_Consultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ConsultarActionPerformed(evt);
            }
        });

        areaBuild.setEditable(false);
        areaBuild.setColumns(20);
        areaBuild.setRows(5);
        jScrollPane2.setViewportView(areaBuild);

        btn_Limpiar.setBackground(new java.awt.Color(3, 79, 149));
        btn_Limpiar.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btn_Limpiar.setForeground(new java.awt.Color(255, 255, 255));
        btn_Limpiar.setText("Limpiar");
        btn_Limpiar.setEnabled(false);
        btn_Limpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_LimpiarActionPerformed(evt);
            }
        });

        btn_Eliminar.setBackground(new java.awt.Color(3, 79, 149));
        btn_Eliminar.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btn_Eliminar.setForeground(new java.awt.Color(255, 255, 255));
        btn_Eliminar.setText("Eliminar");
        btn_Eliminar.setEnabled(false);
        btn_Eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_EliminarActionPerformed(evt);
            }
        });

        btn_Imprimir.setBackground(new java.awt.Color(3, 79, 149));
        btn_Imprimir.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btn_Imprimir.setForeground(new java.awt.Color(255, 255, 255));
        btn_Imprimir.setText("Imprimir");
        btn_Imprimir.setEnabled(false);
        btn_Imprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_ImprimirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_Imprimir)
                .addGap(18, 18, 18)
                .addComponent(btn_Limpiar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_Eliminar)
                .addGap(172, 172, 172))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 578, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 21, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel28)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_BuscarId, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_Consultar)
                .addGap(93, 93, 93))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_Consultar)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel28)
                        .addComponent(txt_BuscarId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 428, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_Limpiar)
                    .addComponent(btn_Eliminar)
                    .addComponent(btn_Imprimir))
                .addGap(13, 13, 13))
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel8.getAccessibleContext().setAccessibleName("");

        jTabbedPane1.addTab("Gestionar Builds", jPanel7);

        jPanel1.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 90, -1, 580));

        btn_CerrarPrograma1.setBackground(new java.awt.Color(255, 102, 102));
        btn_CerrarPrograma1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btn_CerrarPrograma1.setForeground(new java.awt.Color(255, 255, 255));
        btn_CerrarPrograma1.setText("X");
        btn_CerrarPrograma1.setBorder(null);
        btn_CerrarPrograma1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_CerrarPrograma1ActionPerformed(evt);
            }
        });
        jPanel1.add(btn_CerrarPrograma1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 0, 50, 50));

        btn_volverInicioSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/logo inicio de sesion.png"))); // NOI18N
        btn_volverInicioSesion.setBorder(null);
        btn_volverInicioSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_volverInicioSesionActionPerformed(evt);
            }
        });
        jPanel1.add(btn_volverInicioSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 0, 50, 50));
        jPanel1.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 70, 1080, -1));

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Cool Text - Assembly Lab 490122297762540.png"))); // NOI18N
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        getContentPane().add(jPanel1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_CrearBuildActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CrearBuildActionPerformed
        String nombreBuild = txt_NombreBuild.getText().trim();

        if (nombreBuild.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa un nombre para el build.");
            return;
        }

        if (procesadorSeleccionado == null
                || motherboardSeleccionada == null
                || ramSeleccionada == null
                || discoDuroSeleccionado == null
                || tarjetaGraficaSeleccionada == null
                || fuenteSeleccionada == null
                || torreSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Debes seleccionar todos los componentes.");
            return;
        }

        int idBuild = GestorBuildJSON.obtenerProximoId();
        Build nuevoBuild = new Build(idBuild, nombreBuild, usuarioActual);

        nuevoBuild.agregarComponente(procesadorSeleccionado);
        nuevoBuild.agregarComponente(motherboardSeleccionada);
        nuevoBuild.agregarComponente(ramSeleccionada);
        nuevoBuild.agregarComponente(discoDuroSeleccionado);
        nuevoBuild.agregarComponente(tarjetaGraficaSeleccionada);
        nuevoBuild.agregarComponente(fuenteSeleccionada);
        nuevoBuild.agregarComponente(torreSeleccionada);

        GestorBuildJSON.agregarBuild(nuevoBuild);

        txt_IdBuild.setText(String.valueOf(idBuild));

        JOptionPane.showMessageDialog(this,
                " Build creado exitosamente!\n\n"
                + "ID: " + idBuild + "\n"
                + "Nombre: " + nombreBuild + "\n"
                + "Precio Total: $" + String.format("%.2f", nuevoBuild.calcularPrecioTotal()));


    }//GEN-LAST:event_btn_CrearBuildActionPerformed

    private void btn_ModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ModificarActionPerformed
        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de que deseas modificar esta build?",
                "Confirmar modificación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            if (txt_IdBuild.getText().trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Consulta un build primero para modificarlo.");
                return;
            }

            int idBuscado = Integer.parseInt(txt_IdBuild.getText().trim());
            ArrayList<Build> lista = GestorBuildJSON.cargarBuilds();
            boolean encontrado = false;

            for (Build build : lista) {
                if (build.getId() == idBuscado) {
                    build.setNombreBuild(txt_NombreBuild.getText().trim());

                    build.getComponentes().clear();
                    if (procesadorSeleccionado != null) {
                        build.agregarComponente(procesadorSeleccionado);
                    }
                    if (motherboardSeleccionada != null) {
                        build.agregarComponente(motherboardSeleccionada);
                    }
                    if (ramSeleccionada != null) {
                        build.agregarComponente(ramSeleccionada);
                    }
                    if (discoDuroSeleccionado != null) {
                        build.agregarComponente(discoDuroSeleccionado);
                    }
                    if (tarjetaGraficaSeleccionada != null) {
                        build.agregarComponente(tarjetaGraficaSeleccionada);
                    }
                    if (fuenteSeleccionada != null) {
                        build.agregarComponente(fuenteSeleccionada);
                    }
                    if (torreSeleccionada != null) {
                        build.agregarComponente(torreSeleccionada);
                    }

                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                GestorBuildJSON.guardarBuilds(lista);
                JOptionPane.showMessageDialog(this, " Build modificado correctamente.");
            } else {
                JOptionPane.showMessageDialog(this, "No se encontro el build.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID inválido.");
        }
    }//GEN-LAST:event_btn_ModificarActionPerformed

    private void btn_ConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ConsultarActionPerformed
        try {
            int idBuscado = Integer.parseInt(txt_BuscarId.getText().trim());
            ArrayList<Build> lista = GestorBuildJSON.cargarBuilds();

            for (Build b : lista) {
                if (b.getId() == idBuscado) {
                    // Mostrar en campos
                    txt_IdBuild.setText(String.valueOf(b.getId()));
                    txt_NombreBuild.setText(b.getNombreBuild());

                    // Seleccionar en combos
                    for (Componente componente : b.getComponentes()) {
                        String item = "ID:" + componente.getIdComponente() + " | " + componente.getNombre() + " | $" + componente.getPrecio();

                        if (componente instanceof Procesador) {
                            combo_Procesador.setSelectedItem(item);
                        } else if (componente instanceof MotherBoard) {
                            combo_MotherBoard.setSelectedItem(item);
                        } else if (componente instanceof MemoriaRam) {
                            combo_RAM.setSelectedItem(item);
                        } else if (componente instanceof DiscoDuro) {
                            combo_DiscoDuro.setSelectedItem(item);
                        } else if (componente instanceof TarjetaGrafica) {
                            combo_TarjetaGrafica.setSelectedItem(item);
                        } else if (componente instanceof FuenteDePoder) {
                            combo_FuentePoder.setSelectedItem(item);
                        } else if (componente instanceof Torre) {
                            combo_Torre.setSelectedItem(item);
                        }
                    }

                    areaBuild.setText(b.getInfoFormateada());

                    JOptionPane.showMessageDialog(this, " Build encontrado.");
                    return;
                }
            }

            JOptionPane.showMessageDialog(this, " Build no encontrado.");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ingresa un ID válido.");
        }
    }//GEN-LAST:event_btn_ConsultarActionPerformed

    private void btn_LimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_LimpiarActionPerformed
        txt_IdBuild.setText("");
        txt_NombreBuild.setText("");
        txt_BuscarId.setText("");
        txt_PrecioTotal.setText("");

        combo_Torre.setSelectedIndex(0);
        combo_MotherBoard.setSelectedIndex(0);
        combo_RAM.setSelectedIndex(0);
        combo_DiscoDuro.setSelectedIndex(0);
        combo_TarjetaGrafica.setSelectedIndex(0);
        combo_FuentePoder.setSelectedIndex(0);
        combo_Procesador.setSelectedIndex(0);

        areaBuild.setText("");

        procesadorSeleccionado = null;
        motherboardSeleccionada = null;
        ramSeleccionada = null;
        discoDuroSeleccionado = null;
        tarjetaGraficaSeleccionada = null;
        fuenteSeleccionada = null;
        torreSeleccionada = null;

        JOptionPane.showMessageDialog(this, " Campos limpiados.");
    }//GEN-LAST:event_btn_LimpiarActionPerformed

    private void btn_ImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_ImprimirActionPerformed
        ArrayList<Build> lista = GestorBuildJSON.cargarBuilds();

        if (lista.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay builds registrados.");
            areaBuild.setText("");
            return;
        }

        StringBuilder sb = new StringBuilder();
        sb.append("═══════════════════════════════════════\n");
        sb.append("      LISTA DE TODOS LOS BUILDS\n");
        sb.append("═══════════════════════════════════════\n\n");

        for (Build build : lista) {
            sb.append(build.getInfoFormateada()).append("\n\n");
        }

        areaBuild.setText(sb.toString());
        JOptionPane.showMessageDialog(this, "Se imprimieron todos los builds registrados correctamente.");
    }//GEN-LAST:event_btn_ImprimirActionPerformed

    private void btn_EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_EliminarActionPerformed
        int confirmacion = JOptionPane.showConfirmDialog(
                this,
                "¿Estás seguro de que deseas eliminar esta build?\n¡Esta acción no se puede deshacer?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return; // Si elige "No", salir sin hacer nada
        }

        String idTexto = txt_BuscarId.getText().trim();

        if (idTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, " Ingresa el ID en el campo de búsqueda para eliminar la build.");
            return;
        }

        try {
            int id = Integer.parseInt(idTexto);
            ArrayList<Build> listaBuilds = GestorBuildJSON.cargarBuilds();
            boolean eliminada = false;

            for (int i = 0; i < listaBuilds.size(); i++) {
                if (listaBuilds.get(i).getId() == id) {
                    listaBuilds.remove(i);
                    eliminada = true;
                    break;
                }
            }

            if (eliminada) {
                GestorBuildJSON.guardarBuilds(listaBuilds);

                txt_IdBuild.setText("");
                txt_NombreBuild.setText("");
                txt_BuscarId.setText("");
                txt_PrecioTotal.setText("");

                combo_Torre.setSelectedIndex(0);
                combo_MotherBoard.setSelectedIndex(0);
                combo_RAM.setSelectedIndex(0);
                combo_DiscoDuro.setSelectedIndex(0);
                combo_TarjetaGrafica.setSelectedIndex(0);
                combo_FuentePoder.setSelectedIndex(0);
                combo_Procesador.setSelectedIndex(0);

                areaBuild.setText("");

                procesadorSeleccionado = null;
                motherboardSeleccionada = null;
                ramSeleccionada = null;
                discoDuroSeleccionado = null;
                tarjetaGraficaSeleccionada = null;
                fuenteSeleccionada = null;
                torreSeleccionada = null;

                JOptionPane.showMessageDialog(this, "️ Build eliminada correctamente del JSON.");
            } else {
                JOptionPane.showMessageDialog(this, " La build con ese ID aún no ha sido creada.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "️ El ID debe ser un número válido.");
        }
    }//GEN-LAST:event_btn_EliminarActionPerformed

    private void btn_CerrarPrograma1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_CerrarPrograma1ActionPerformed
        int opcion = JOptionPane.showConfirmDialog(
                null,
                "¿Deseas salir del programa?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (opcion == JOptionPane.YES_OPTION) {
            System.exit(0);
        }

    }//GEN-LAST:event_btn_CerrarPrograma1ActionPerformed

    private void btn_volverInicioSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_volverInicioSesionActionPerformed
        int opcion = JOptionPane.showConfirmDialog(this,
                "¿Deseas volver a la pantalla de inicio de sesion?",
                "Confirmar accion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (opcion == JOptionPane.YES_OPTION) {
            // Abrir la ventana de inicio
            VentanaInicio inicio = new VentanaInicio();
            inicio.setVisible(true);

            // Cerrar la ventana actual
            this.dispose();
        }
    }//GEN-LAST:event_btn_volverInicioSesionActionPerformed

    private void txt_PrecioTotalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_PrecioTotalActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_PrecioTotalActionPerformed

    private void combo_TorreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_TorreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combo_TorreActionPerformed

    private void txt_IdBuildActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_IdBuildActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_IdBuildActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaBuild().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea areaBuild;
    private javax.swing.JButton btn_CerrarPrograma1;
    private javax.swing.JButton btn_Consultar;
    private javax.swing.JButton btn_CrearBuild;
    private javax.swing.JButton btn_Eliminar;
    private javax.swing.JButton btn_Imprimir;
    private javax.swing.JButton btn_Limpiar;
    private javax.swing.JButton btn_Modificar;
    private javax.swing.JButton btn_volverInicioSesion;
    private javax.swing.JComboBox<String> combo_DiscoDuro;
    private javax.swing.JComboBox<String> combo_FuentePoder;
    private javax.swing.JComboBox<String> combo_MotherBoard;
    private javax.swing.JComboBox<String> combo_Procesador;
    private javax.swing.JComboBox<String> combo_RAM;
    private javax.swing.JComboBox<String> combo_TarjetaGrafica;
    private javax.swing.JComboBox<String> combo_Torre;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField txt_BuscarId;
    private javax.swing.JTextField txt_IdBuild;
    private javax.swing.JTextField txt_NombreBuild;
    private javax.swing.JTextField txt_PrecioTotal;
    // End of variables declaration//GEN-END:variables

}
