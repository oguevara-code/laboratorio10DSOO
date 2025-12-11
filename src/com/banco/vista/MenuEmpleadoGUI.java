package com.banco.vista;

import com.banco.controlador.ControladorBancoGUI;
import com.banco.modelo.UsuarioEmpleado;
import javax.swing.JOptionPane;
import javax.swing.GroupLayout;
import javax.swing.LayoutStyle;
import javax.swing.WindowConstants;

public class MenuEmpleadoGUI extends javax.swing.JFrame {
    
    private ControladorBancoGUI ctrl;
    private UsuarioEmpleado usuarioActual;

    public MenuEmpleadoGUI(ControladorBancoGUI ctrl, UsuarioEmpleado usuario) {
        this.ctrl = ctrl;
        this.usuarioActual = usuario;
        initComponents();
        this.setTitle("Menú Empleado: " + usuario.getEmpleado().getNombre());
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnGestionarCitas = new javax.swing.JButton();
        btnRegistrarAtencion = new javax.swing.JButton();
        btnHistorialCitas = new javax.swing.JButton();
        btnCerrarSesion = new javax.swing.JButton();
        btnRegistrarCliente = new javax.swing.JButton();
        btnCrearCuenta = new javax.swing.JButton();
        btnBuscarCliente = new javax.swing.JButton();
        btnAjusteCuentas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnGestionarCitas.setText("Gestionar Citas de Clientes");
        btnGestionarCitas.addActionListener(this::btnGestionarCitasActionPerformed);

        btnRegistrarAtencion.setText("Registrar Atencion");
        btnRegistrarAtencion.addActionListener(this::btnRegistrarAtencionActionPerformed);

        btnHistorialCitas.setText("Historial de Citas");
        btnHistorialCitas.addActionListener(this::btnHistorialCitasActionPerformed);

        btnCerrarSesion.setText("Cerrar Sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        btnRegistrarCliente.setText("Registrar Cliente Nuevo");
        btnRegistrarCliente.addActionListener(this::btnRegistrarClienteActionPerformed);

        btnCrearCuenta.setText("Crear Cuenta Nueva");
        btnCrearCuenta.addActionListener(this::btnCrearCuentaActionPerformed);

        btnBuscarCliente.setText("Buscar / Editar Cliente");
        btnBuscarCliente.addActionListener(this::btnBuscarClienteActionPerformed);

        btnAjusteCuentas.setText("Ajuste de Cuentas / Revisar Transferencia");
        btnAjusteCuentas.addActionListener(this::btnAjusteCuentasActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(133, 133, 133)
                .addComponent(btnAjusteCuentas)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnCrearCuenta, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(182, Short.MAX_VALUE)
                        .addComponent(btnBuscarCliente)))
                .addGap(238, 238, 238))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(172, 172, 172)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnRegistrarAtencion, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnGestionarCitas)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(170, 170, 170)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnHistorialCitas, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnRegistrarCliente))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(22, Short.MAX_VALUE)
                .addComponent(btnGestionarCitas)
                .addGap(18, 18, 18)
                .addComponent(btnRegistrarAtencion)
                .addGap(18, 18, 18)
                .addComponent(btnHistorialCitas)
                .addGap(18, 18, 18)
                .addComponent(btnRegistrarCliente)
                .addGap(24, 24, 24)
                .addComponent(btnCrearCuenta)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBuscarCliente)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnAjusteCuentas)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCerrarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHistorialCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialCitasActionPerformed
        // TODO add your handling code here:
            // Reutiliza la misma GUI, asumiendo que internamente usa el controlador para obtener datos históricos.
            com.banco.vista.GestionCitasAdminGUI historialCitas = 
                    new com.banco.vista.GestionCitasAdminGUI(this.ctrl, this.usuarioActual);
            historialCitas.setTitle("Historial de Citas Atendidas"); // Cambiar título para reflejar el contexto
            historialCitas.setVisible(true);
    }//GEN-LAST:event_btnHistorialCitasActionPerformed

    private void btnGestionarCitasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGestionarCitasActionPerformed
        // TODO add your handling code here:
       
            // Se pasa el controlador y el usuario empleado para filtrar las citas.
            com.banco.vista.GestionCitasAdminGUI gestionCitas = 
                    new com.banco.vista.GestionCitasAdminGUI(this.ctrl, this.usuarioActual);
            gestionCitas.setVisible(true);
    }//GEN-LAST:event_btnGestionarCitasActionPerformed

    private void btnRegistrarAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarAtencionActionPerformed
        // TODO add your handling code here:
        final int MODO_ATENCION = com.banco.vista.MenuBuscarUsuarioGUI.MODO_REGISTRAR_ATENCION;

        try {
            // 2. Abrir la ventana de búsqueda, indicando que el objetivo final es Registrar Atención
            com.banco.vista.MenuBuscarUsuarioGUI buscarUsuario = 
                    new com.banco.vista.MenuBuscarUsuarioGUI(this.ctrl, MODO_ATENCION);

            buscarUsuario.setVisible(true);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al abrir la ventana de Registro de Atención: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnRegistrarAtencionActionPerformed

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        // TODO add your handling code here:
        this.dispose(); 
        new Login(ctrl).setVisible(true);
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    private void btnRegistrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarClienteActionPerformed
        // TODO add your handling code here:
            com.banco.vista.MenuRegistrarCliente registrarCliente = 
                    new com.banco.vista.MenuRegistrarCliente(this.ctrl);
            registrarCliente.setVisible(true); 
    }//GEN-LAST:event_btnRegistrarClienteActionPerformed

    private void btnCrearCuentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearCuentaActionPerformed
        // TODO add your handling code here:
        com.banco.vista.MenuRegistrarCuenta registrarCuentaGUI = 
        new com.banco.vista.MenuRegistrarCuenta(this.ctrl); 

    registrarCuentaGUI.setVisible(true);
    }//GEN-LAST:event_btnCrearCuentaActionPerformed

    private void btnBuscarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarClienteActionPerformed
        // TODO add your handling code here:
        final int MODO_BUSQUEDA = com.banco.vista.MenuBuscarUsuarioGUI.MODO_BUSCAR_SIMPLE;

        // Llama al constructor pasando el controlador Y el modo de operación.
        com.banco.vista.MenuBuscarUsuarioGUI buscarUsuario = 
                new com.banco.vista.MenuBuscarUsuarioGUI(this.ctrl, MODO_BUSQUEDA); // <-- CORRECCIÓN APLICADA

        buscarUsuario.setVisible(true);
    }//GEN-LAST:event_btnBuscarClienteActionPerformed

    private void btnAjusteCuentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjusteCuentasActionPerformed
        // TODO add your handling code here:
        String[] opciones = {"Realizar Depósito (Ajuste)", "Realizar Retiro (Ajuste)"};
        int seleccion = JOptionPane.showOptionDialog(this,
                "Seleccione el tipo de ajuste contable:",
                "Ajustes de Cuenta",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]);

        if (seleccion == JOptionPane.CLOSED_OPTION) {
            return;
        }

        // 🛑 Determinar el modo de la Ventana de Búsqueda
        int modoBusqueda;
        if (seleccion == 0) { // Depósito
            modoBusqueda = com.banco.vista.MenuBuscarUsuarioGUI.MODO_AJUSTE_DEPOSITO;
        } else { // Retiro
            modoBusqueda = com.banco.vista.MenuBuscarUsuarioGUI.MODO_AJUSTE_RETIRO;
        }

        try {
            // Abrir la ventana de búsqueda, indicando que el objetivo final es un AJUSTE
            com.banco.vista.MenuBuscarUsuarioGUI buscarUsuario = 
                    new com.banco.vista.MenuBuscarUsuarioGUI(this.ctrl, modoBusqueda);

            buscarUsuario.setVisible(true);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al abrir la ventana de Ajuste: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnAjusteCuentasActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAjusteCuentas;
    private javax.swing.JButton btnBuscarCliente;
    private javax.swing.JButton btnCerrarSesion;
    private javax.swing.JButton btnCrearCuenta;
    private javax.swing.JButton btnGestionarCitas;
    private javax.swing.JButton btnHistorialCitas;
    private javax.swing.JButton btnRegistrarAtencion;
    private javax.swing.JButton btnRegistrarCliente;
    // End of variables declaration//GEN-END:variables

}