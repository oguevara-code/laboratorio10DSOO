/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.banco.vista;

import com.banco.controlador.ControladorBancoGUI;
import com.banco.modelo.UsuarioEmpleado;
import com.banco.modelo.Atencion;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author A C E R
 */
public class GestionCitasAdminGUI extends javax.swing.JFrame {
    
    private final ControladorBancoGUI ctrl;
    private final UsuarioEmpleado usuarioActual;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestionCitasAdminGUI.class.getName());
    private static final String[] TITULOS_COLUMNAS = {
        "ID Cita", "Cliente", "Empleado", "Motivo (Resumen)", "Estado"
    };
    /**
     * Creates new form GestionCitasAdminGUI
     */
    public GestionCitasAdminGUI(ControladorBancoGUI ctrl) {
        this.ctrl = ctrl;
        this.usuarioActual = null;
        initComponents();
        this.setTitle("Gestión Total de Citas (Administrador)");
        this.setLocationRelativeTo(null);
        // Usar DISPOSE_ON_CLOSE para no cerrar toda la aplicación al cerrar esta ventana
        this.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE); 
        
        // 3. Cargar los datos al iniciar la ventana
        cargarDatosEnTabla();
        inicializarTablaCitas();
    }
    
    public GestionCitasAdminGUI(ControladorBancoGUI ctrl, UsuarioEmpleado usuario) {
        this.ctrl = ctrl;
        this.usuarioActual = usuario; // <- Asigna el usuario empleado
        initComponents();
        this.setTitle("Gestión de Mis Citas: " + usuario.getEmpleado().getNombre());
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        
        cargarCitasPorEmpleado(); // <-- Nuevo método para cargar solo las citas del empleado
        inicializarTablaCitas();
    }
    
    private void cargarCitasPorEmpleado() {
        DefaultTableModel model = (DefaultTableModel) tblListaCitas.getModel();
        model.setRowCount(0); // Limpiar filas existentes

        // Verificar si el usuario actual es null, aunque no debería pasar en este constructor.
        if (this.usuarioActual == null) {
            JOptionPane.showMessageDialog(this, "Error: Usuario Empleado no definido.", "Error de Lógica", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // 1. Asumimos que ctrl.obtenerCitasPorEmpleado existe y toma el ID del Empleado.
            // Debes asegurarte de que este método exista en tu ControladorBancoGUI.
            String idEmpleado = this.usuarioActual.getEmpleado().getIdEmpleado();
            List<Atencion> listaCitas = ctrl.obtenerCitasPorEmpleado(idEmpleado);

            if (listaCitas.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No tienes citas asignadas o pendientes.", "Información", JOptionPane.INFORMATION_MESSAGE);
            }

            // 2. Llenar la tabla con los datos
            for (Atencion cita : listaCitas) {
                String estado = cita.isAtendido() ? "✅ Atendida" : "⏳ Pendiente";
                model.addRow(new Object[]{
                    cita.getId(),
                    cita.getCliente().getNombre(),
                    cita.getEmpleado().getNombre(),
                    cita.getMotivo().length() > 30 ? cita.getMotivo().substring(0, 27) + "..." : cita.getMotivo(),
                    estado
                });
            }
        } catch (Exception ex) {
            logger.severe("Error al cargar citas de empleado: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, "Error al cargar tus citas.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void cargarDatosEnTabla() {
        DefaultTableModel model = (DefaultTableModel) tblListaCitas.getModel();
        model.setRowCount(0); // Limpiar filas existentes

        try {
            List<Atencion> listaCitas = ctrl.obtenerTodasLasCitas();

            for (Atencion cita : listaCitas) {
                String estado = cita.isAtendido() ? "✅ Atendida" : "⏳ Pendiente";
                model.addRow(new Object[]{
                    cita.getId(),
                    cita.getCliente().getNombre(),
                    cita.getEmpleado().getNombre(),
                    cita.getMotivo().length() > 30 ? cita.getMotivo().substring(0, 27) + "..." : cita.getMotivo(), // Cortar motivo
                    estado
                });
            }
        } catch (Exception ex) {
            logger.severe("Error al cargar citas: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, "Error al cargar las citas del banco.", "Error de Datos", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void inicializarTablaCitas() {
        DefaultTableModel model = new DefaultTableModel(TITULOS_COLUMNAS, 0) {
            // Esto asegura que las celdas no sean editables
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblListaCitas.setModel(model);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblListaCitas = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        txtFiltroCitas = new javax.swing.JTextField();
        btnMarcarAtendida = new javax.swing.JButton();
        btnVerDetalles = new javax.swing.JButton();
        btnRefrescarTabla = new javax.swing.JButton();
        btnCerrarVentana = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblListaCitas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblListaCitas);

        jLabel1.setText("Buscar por Cliente, Empleado o DNI: ");

        btnMarcarAtendida.setText("Marcar Atendida");
        btnMarcarAtendida.addActionListener(this::btnMarcarAtendidaActionPerformed);

        btnVerDetalles.setText("Ver Detalles");
        btnVerDetalles.addActionListener(this::btnVerDetallesActionPerformed);

        btnRefrescarTabla.setText("Refrescar Tabla");
        btnRefrescarTabla.addActionListener(this::btnRefrescarTablaActionPerformed);

        btnCerrarVentana.setText("Cerrar Ventana");
        btnCerrarVentana.addActionListener(this::btnCerrarVentanaActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtFiltroCitas, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnRefrescarTabla)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(btnMarcarAtendida)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(19, 19, 19)
                                    .addComponent(btnVerDetalles)))
                            .addComponent(btnCerrarVentana))))
                .addContainerGap(29, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFiltroCitas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(btnMarcarAtendida)
                        .addGap(18, 18, 18)
                        .addComponent(btnVerDetalles)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnRefrescarTabla)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCerrarVentana)))
                .addContainerGap(152, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnMarcarAtendidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMarcarAtendidaActionPerformed
        // TODO add your handling code here:                                          
        int filaSeleccionada = tblListaCitas.getSelectedRow();
        
        if (filaSeleccionada == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Debe seleccionar una cita para marcar.", "Advertencia", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        // Asumiendo que el ID de la cita está en la primera columna (índice 0)
        String idCita = tblListaCitas.getValueAt(filaSeleccionada, 0).toString();
        
        try {
            if (ctrl.marcarCitaComoAtendida(idCita)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Cita ID " + idCita + " marcada como atendida con éxito.");
                cargarDatosEnTabla(); // Recargar la tabla para mostrar el cambio de estado
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "No se pudo marcar la cita (quizás ya estaba atendida o el ID no existe).", "Error de Actualización", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            logger.severe("Error al marcar cita como atendida: " + e.getMessage());
            javax.swing.JOptionPane.showMessageDialog(this, "Ocurrió un error inesperado al actualizar la cita.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnMarcarAtendidaActionPerformed

    private void btnVerDetallesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerDetallesActionPerformed
        // TODO add your handling code here:
        int filaSeleccionada = tblListaCitas.getSelectedRow();

        if (filaSeleccionada == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Debe seleccionar una cita para ver los detalles.", "Advertencia", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Asumiendo que el ID de la cita está en la primera columna (índice 0)
        String idCita = tblListaCitas.getValueAt(filaSeleccionada, 0).toString();
        
        try {
            // Se asume que existe un método en el controlador para buscar la cita por ID
            com.banco.modelo.Atencion citaDetalles = ctrl.buscarCitaPorId(idCita); 
            
            if (citaDetalles != null) {
                String mensaje = String.format(
                    "--- DETALLES DE CITA ID: %s ---\n" +
                    "Cliente: %s (DNI: %s)\n" +
                    "Empleado Asignado: %s\n" +
                    "Fecha y Hora: %s\n" +
                    "Estado: %s\n" +
                    "Motivo Completo:\n%s",
                    citaDetalles.getId(),
                    citaDetalles.getCliente().getNombre(),
                    citaDetalles.getCliente().getDni(),
                    citaDetalles.getEmpleado().getNombre(),
                    citaDetalles.getFechaHora().toString(), 
                    citaDetalles.isAtendido() ? "ATENDIDA" : "PENDIENTE",
                    citaDetalles.getMotivo()
                );
                
                javax.swing.JOptionPane.showMessageDialog(this, mensaje, "Detalles de Cita ID: " + idCita, javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } else {
                 javax.swing.JOptionPane.showMessageDialog(this, "Cita no encontrada en el sistema.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            logger.severe("Error al obtener detalles de cita: " + e.getMessage());
            javax.swing.JOptionPane.showMessageDialog(this, "Ocurrió un error al cargar los detalles.", "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnVerDetallesActionPerformed

    private void btnRefrescarTablaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefrescarTablaActionPerformed
        if (this.usuarioActual == null) {
            // Modo Administrador
            cargarDatosEnTabla();
        } else {
            // Modo Empleado
            cargarCitasPorEmpleado();
        }

        // Mensaje de éxito
        javax.swing.JOptionPane.showMessageDialog(this, "Lista de citas actualizada.");
    }//GEN-LAST:event_btnRefrescarTablaActionPerformed

    private void btnCerrarVentanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarVentanaActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnCerrarVentanaActionPerformed

   

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarVentana;
    private javax.swing.JButton btnMarcarAtendida;
    private javax.swing.JButton btnRefrescarTabla;
    private javax.swing.JButton btnVerDetalles;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblListaCitas;
    private javax.swing.JTextField txtFiltroCitas;
    // End of variables declaration//GEN-END:variables
}
