package com.banco.ejecucion;

import com.banco.modelo.*;
import com.banco.controlador.ControladorBancoGUI;
import com.banco.vista.Login;
import com.banco.dao.*;
import java.sql.Connection;

public class SistemaBanco {

    public static void main(String[] args) {

        Connection conexion = ConexionBD.getConexion();
        if (conexion == null) {
            System.err.println("ERROR: No se pudo conectar a la BD.");
            return;
        }
        
        Empleado empleadoAdminPrueba = new Empleado(
            "99988877A",             
            "Admin",                 
            "Sede Central 101",      
            "999999999",           
            "admin@banco.com",       
            "Gerente de Sistemas"   
        );

        // 2. Crear un Usuario Administrador y asociarlo al empleado
        Usuario usuarioAdminPrueba = new UsuarioAdministrador(
            "admin", 
            "Admin01A", 
            empleadoAdminPrueba
        );

        
        Banco banco = new Banco(conexion);
        
        banco.cargarClientes();
        banco.cargarEmpleados();
        banco.cargarUsuarios();
        banco.cargarCuentas();

        ControladorBancoGUI ctrl = new ControladorBancoGUI(banco);

        javax.swing.SwingUtilities.invokeLater(() -> {
            Login login = new Login(ctrl);
            login.setVisible(true);
        });
    }
}
