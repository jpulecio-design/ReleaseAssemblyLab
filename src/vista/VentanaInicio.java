package vista;

import javax.swing.JOptionPane;
import modelo.Cliente;
import modelo.Usuario;


public class VentanaInicio extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaInicio.class.getName());

 
    public VentanaInicio() {
        initComponents();
        setResizable(false);
        setTitle("Inicio de Sesion");
        setLocationRelativeTo(null);
        this.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txt_usuario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        combo_usuario = new javax.swing.JComboBox<>();
        txt_contraseña = new javax.swing.JPasswordField();
        jLabel4 = new javax.swing.JLabel();
        btn_iniciar = new javax.swing.JButton();
        btn_registrar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        jLabel2.setText("Usuario");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 340, -1, -1));

        txt_usuario.setBackground(new java.awt.Color(239, 239, 239));
        txt_usuario.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_usuario.setBorder(null);
        txt_usuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_usuarioActionPerformed(evt);
            }
        });
        jPanel2.add(txt_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 360, 310, 40));

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        jLabel3.setText("Tipo de Usuario");
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 240, -1, -1));

        combo_usuario.setBackground(new java.awt.Color(239, 239, 239));
        combo_usuario.setFont(new java.awt.Font("Bahnschrift", 0, 18)); // NOI18N
        combo_usuario.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Cliente", "Administrador" }));
        combo_usuario.setAutoscrolls(true);
        combo_usuario.setBorder(null);
        combo_usuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_usuarioActionPerformed(evt);
            }
        });
        jPanel2.add(combo_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 270, 170, 30));

        txt_contraseña.setBackground(new java.awt.Color(239, 239, 239));
        txt_contraseña.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txt_contraseña.setBorder(null);
        jPanel2.add(txt_contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 450, 310, 40));

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        jLabel4.setText("Contraseña");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 430, 114, -1));

        btn_iniciar.setBackground(new java.awt.Color(3, 79, 149));
        btn_iniciar.setFont(new java.awt.Font("Bahnschrift", 0, 18)); // NOI18N
        btn_iniciar.setForeground(new java.awt.Color(255, 255, 255));
        btn_iniciar.setText("Iniciar Sesion");
        btn_iniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_iniciarActionPerformed(evt);
            }
        });
        jPanel2.add(btn_iniciar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 530, 150, 40));

        btn_registrar.setBackground(new java.awt.Color(3, 79, 149));
        btn_registrar.setFont(new java.awt.Font("Bahnschrift", 0, 18)); // NOI18N
        btn_registrar.setForeground(new java.awt.Color(255, 255, 255));
        btn_registrar.setText("Registrar");
        btn_registrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrarActionPerformed(evt);
            }
        });
        jPanel2.add(btn_registrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 530, 130, 40));

        jLabel1.setFont(new java.awt.Font("Bahnschrift", 0, 36)); // NOI18N
        jLabel1.setText("Inicio de Sesion");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 150, 264, -1));

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/assemblyGraficoREZISE.png"))); // NOI18N
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 0, -1, -1));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Cool Text - Assembly Lab 490122297762540.png"))); // NOI18N
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 30, -1, -1));

        getContentPane().add(jPanel2);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_iniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_iniciarActionPerformed
        String nombre = txt_usuario.getText().trim();  //obtiene informacion de los campos de texto
        String contraseña = new String(txt_contraseña.getPassword()).trim();
        String tipo = combo_usuario.getSelectedItem().toString();

        if (nombre.isEmpty() || contraseña.isEmpty()) {   //validacion de campos llenos
            JOptionPane.showMessageDialog(null, "Debe ingresar usuario y contraseña");
            return;
        }

        // Autenticar contra JSON
        Usuario usuario = Utilidades.GestorUsuarioJSON.autenticar(nombre, contraseña, tipo); //llama al metodo autenticar para que confirme la existencia del usuario
        if (usuario != null) {  //la autenticacion fue exitosa
            JOptionPane.showMessageDialog(this, "Bienvenido " + tipo + ": " + nombre);

            if (tipo.equals("Administrador")) {   //si es admin abre su ventana
                new Ventana().setVisible(true);
            } else {
                new VentanaBuild(usuario).setVisible(true); //  sino a cliente
            }
            this.dispose();   //cierra la ventana
            return;    //evita que se ejecute el resto del metodo
        }

        // Accesos "duros" también debes crear un objeto Usuario
        if (nombre.equals("diego") && contraseña.equals("777") && tipo.equals("Cliente")) {
            // Crear un objeto Usuario real (Cliente)
            Usuario usuarioTemporal = new Cliente(0, "diego", "777");
            new VentanaBuild(usuarioTemporal).setVisible(true); //  PASAR EL OBJETO
            this.dispose();
            return;
        }

        JOptionPane.showMessageDialog(this, "Usuario, contraseña o tipo incorrecto.");
    }//GEN-LAST:event_btn_iniciarActionPerformed

    private void btn_registrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrarActionPerformed
        VentanaRegistro ventana = new VentanaRegistro();
        ventana.setVisible(true);
        ventana.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_btn_registrarActionPerformed

    private void txt_usuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_usuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_usuarioActionPerformed

    private void combo_usuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_usuarioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_combo_usuarioActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new VentanaInicio().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_iniciar;
    private javax.swing.JButton btn_registrar;
    private javax.swing.JComboBox<String> combo_usuario;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField txt_contraseña;
    private javax.swing.JTextField txt_usuario;
    // End of variables declaration//GEN-END:variables
}
