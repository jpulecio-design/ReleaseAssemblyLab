package vista;

import javax.swing.JOptionPane;
import modelo.*;

public class VentanaRegistro extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaRegistro.class.getName());

    Usuario usuario;  //asociacion

    public VentanaRegistro() {
        initComponents();
        setResizable(false);
        setTitle("Ventana Registro");
        setLocationRelativeTo(null);
        this.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txt_usuario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        combo_usuario = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txt_contraseña = new javax.swing.JPasswordField();
        btn_registrar = new javax.swing.JButton();
        btn_login = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setForeground(new java.awt.Color(0, 153, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        jLabel2.setText("Usuario");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, 100, -1));

        txt_usuario.setBackground(new java.awt.Color(239, 239, 239));
        txt_usuario.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        txt_usuario.setBorder(null);
        jPanel1.add(txt_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 360, 310, 40));

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        jLabel3.setText("Tipo de Usuario");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, -1, -1));

        combo_usuario.setBackground(new java.awt.Color(239, 239, 239));
        combo_usuario.setFont(new java.awt.Font("Bahnschrift", 0, 18)); // NOI18N
        combo_usuario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cliente", "Administrador" }));
        combo_usuario.setBorder(null);
        jPanel1.add(combo_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 270, -1, 30));

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        jLabel4.setText("Contraseña");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 430, 114, -1));

        txt_contraseña.setBackground(new java.awt.Color(239, 239, 239));
        txt_contraseña.setFont(new java.awt.Font("Bahnschrift", 0, 12)); // NOI18N
        txt_contraseña.setBorder(null);
        jPanel1.add(txt_contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 450, 310, 40));

        btn_registrar.setBackground(new java.awt.Color(3, 79, 149));
        btn_registrar.setFont(new java.awt.Font("Bahnschrift", 0, 18)); // NOI18N
        btn_registrar.setForeground(new java.awt.Color(255, 255, 255));
        btn_registrar.setText("Registrar");
        btn_registrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrarActionPerformed(evt);
            }
        });
        jPanel1.add(btn_registrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 530, 130, 40));

        btn_login.setBackground(new java.awt.Color(3, 79, 149));
        btn_login.setFont(new java.awt.Font("Bahnschrift", 0, 18)); // NOI18N
        btn_login.setForeground(new java.awt.Color(255, 255, 255));
        btn_login.setText("Iniciar Sesion");
        btn_login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_loginActionPerformed(evt);
            }
        });
        jPanel1.add(btn_login, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 530, 150, 40));

        jLabel1.setFont(new java.awt.Font("Bahnschrift", 0, 36)); // NOI18N
        jLabel1.setText("Registro");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 150, 140, 40));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/assemblyGraficoREZISE.png"))); // NOI18N
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 0, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Cool Text - Assembly Lab 490122297762540.png"))); // NOI18N
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, -1, -1));

        getContentPane().add(jPanel1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_loginActionPerformed
        VentanaInicio vista = new VentanaInicio();
        vista.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btn_loginActionPerformed

    private void btn_registrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrarActionPerformed
        String nombre = txt_usuario.getText().trim();    //toma los valores de las cajas
        String contraseña = new String(txt_contraseña.getPassword()).trim();
        String tipo = combo_usuario.getSelectedItem().toString();

        if (nombre.isEmpty() || contraseña.isEmpty()) {  //condicional para completar todos los campos
            JOptionPane.showMessageDialog(this, "Completa todos los campos");
            return;
        }

        // Verificar si ya existe en JSON por medio de un metodo de busqueda
        if (Utilidades.GestorUsuarioJSON.buscarPorNombre(nombre) != null) {
            JOptionPane.showMessageDialog(this, "Este usuario ya existe");
            return;
        }

        Usuario nuevo;  //variable de tipo usuario
        switch (tipo) {        //se instancia el tipo de usuario que haya sido creado
            case "Administrador":
            nuevo = new Administrador(0, nombre, contraseña);
            break;
            case "Cliente":
            nuevo = new Cliente(0, nombre, contraseña);
            break;
            default:            //default por si hay algun tipo de error
            JOptionPane.showMessageDialog(this, "Tipo de usuario inválido.");
            return;
        }

        Utilidades.GestorUsuarioJSON.agregarUsuario(nuevo);   //se agrega el usuario creado en cuestion
        limpiarCampos();        //se limpian los campos con el metodo auxiliar
        JOptionPane.showMessageDialog(this, "Usuario registrado como " + tipo);
    }//GEN-LAST:event_btn_registrarActionPerformed
    private void limpiarCampos() {   //metodo para limpiar mis cajas
        txt_usuario.setText("");
        // Seleccionar primer ítem del combo (asume que "Cliente" es el primero)
        if (combo_usuario.getItemCount() > 0) {
            combo_usuario.setSelectedIndex(0);
        }
        txt_contraseña.setText("");
    }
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

        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaInicio().setVisible(true));
        
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_login;
    private javax.swing.JButton btn_registrar;
    private javax.swing.JComboBox<String> combo_usuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txt_contraseña;
    private javax.swing.JTextField txt_usuario;
    // End of variables declaration//GEN-END:variables
}
