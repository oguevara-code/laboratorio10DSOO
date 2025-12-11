
package com.banco.vista;

import com.banco.controlador.ControladorBancoGUI;
import com.banco.modelo.UsuarioAdministrador;
import javax.swing.JOptionPane;
import com.banco.vista.MenuCrearUsuario; 
import com.banco.vista.MenuBuscarUsuarioGUI; 
import com.banco.vista.Login;


public class MenuAdminGUI extends javax.swing.JFrame {
    
    private final ControladorBancoGUI ctrl;
    private UsuarioAdministrador usuarioActual;

    public MenuAdminGUI(ControladorBancoGUI ctrl, UsuarioAdministrador usuario) {
        this.ctrl = ctrl;
        this.usuarioActual = usuario;
        initComponents();
        this.setTitle("Menú Administrador: " + usuario.getNombreUsuario());
        setLocationRelativeTo(null);
    }
  

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnCrearUsuario = new javax.swing.JButton();
        btnModificarUsuario = new javax.swing.JButton();
        btnGestionCitasGral = new javax.swing.JButton();
        btnAccesoCompleto = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnCrearUsuario.setText("Crear Usuario");
        btnCrearUsuario.addActionListener(this::btnCrearUsuarioActionPerformed);

        btnModificarUsuario.setText("Modificar Usuario/Eliminar Usuario");
        btnModificarUsuario.addActionListener(this::btnModificarUsuarioActionPerformed);

        btnGestionCitasGral.setText("Gestionar todas las Citas");
        btnGestionCitasGral.addActionListener(this::btnGestionCitasGralActionPerformed);

        btnAccesoCompleto.setText("Parametros del Sistema");
        btnAccesoCompleto.addActionListener(this::btnAccesoCompletoActionPerformed);

        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(btnModificarUsuario))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(133, 133, 133)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnGestionCitasGral)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(btnAccesoCompleto, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnCrearUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(layout.createSequentialGroup()
                                    .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(15, 15, 15))))))
                .addContainerGap(116, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(btnCrearUsuario)
                .addGap(33, 33, 33)
                .addComponent(btnModificarUsuario)
                .addGap(28, 28, 28)
                .addComponent(btnGestionCitasGral)
                .addGap(34, 34, 34)
                .addComponent(btnAccesoCompleto)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGestionCitasGralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionCitasGralActionPerformed
        // TODO add your handling code here:
        com.banco.vista.GestionCitasAdminGUI citasAdminGUI = new com.banco.vista.GestionCitasAdminGUI(this.ctrl);
        citasAdminGUI.setVisible(true);
    }//GEN-LAST:event_btnGestionCitasGralActionPerformed

    private void btnCrearUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearUsuarioActionPerformed
        // TODO add your handling code here:
        MenuCrearUsuario crearUsuarioVentana = new MenuCrearUsuario(this.ctrl);

        // 2. Mostrar la nueva ventana
        crearUsuarioVentana.setVisible(true);
    }//GEN-LAST:event_btnCrearUsuarioActionPerformed

    private void btnModificarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarUsuarioActionPerformed
        // TODO add your handling code here:
        MenuBuscarUsuarioGUI buscarUsuarioVentana = new MenuBuscarUsuarioGUI(this.ctrl, MenuBuscarUsuarioGUI.MODO_MODIFICAR);
        buscarUsuarioVentana.setVisible(true);
    }//GEN-LAST:event_btnModificarUsuarioActionPerformed

    private void btnAccesoCompletoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAccesoCompletoActionPerformed
        // TODO add your handling code here:
        try {
            
            com.banco.vista.GestionParametrosGUI parametrosGUI = 
                    new com.banco.vista.GestionParametrosGUI(this.ctrl); 

          
            parametrosGUI.setVisible(true);

        } catch (Exception e) {
            // Manejo de error si la ventana no se abre correctamente
            // Es buena práctica usar un logger en lugar de solo System.err
            java.util.logging.Logger.getLogger(MenuAdminGUI.class.getName())
                    .log(java.util.logging.Level.SEVERE, "Error al abrir Gestión de Parámetros", e);

            javax.swing.JOptionPane.showMessageDialog(this, 
                    "Error al abrir la Gestión de Parámetros: " + e.getMessage(), 
                    "Error de Acceso", 
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAccesoCompletoActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        // TODO add your handling code here:
        Login login = new Login(this.ctrl);
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnCerrarSesionActionPerformed



    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAccesoCompleto;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnCrearUsuario;
    private javax.swing.JButton btnGestionCitasGral;
    private javax.swing.JButton btnModificarUsuario;
    // End of variables declaration//GEN-END:variables
}
