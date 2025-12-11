package com.banco.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ConexionBD {
    
    private static final Logger logger = Logger.getLogger(ConexionBD.class.getName());
    
    // Configuración de la base de datos
    private static final String URL = "jdbc:mysql://localhost:3306/banco";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = ""; // Cambiar según tu configuración
    
    private static Connection conexion = null;
    
    // Constructor privado (patrón Singleton)
    private ConexionBD() {}
    
    /**
     * Obtiene una conexión a la base de datos
     * @return Connection objeto de conexión
     */
    public static Connection getConexion() {
        if (conexion == null) {
            try {
                // Cargar el driver de MySQL
                Class.forName("com.mysql.cj.jdbc.Driver");
                
                // Establecer la conexión
                conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
                
                logger.log(Level.INFO, "Conexión exitosa a la base de datos");
                
            } catch (ClassNotFoundException e) {
                logger.log(Level.SEVERE, "Driver de MySQL no encontrado", e);
                System.err.println("Error: Driver de MySQL no encontrado");
                System.err.println("Asegúrate de tener el conector MySQL en tu proyecto");
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error al conectar con la base de datos", e);
                System.err.println("Error al conectar con la base de datos");
                System.err.println("Verifica URL, usuario y contraseña");
            }
        }
        return conexion;
    }
    
    /**
     * Cierra la conexión a la base de datos
     */
    public static void cerrarConexion() {
        if (conexion != null) {
            try {
                conexion.close();
                conexion = null;
                logger.log(Level.INFO, "Conexión cerrada exitosamente");
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error al cerrar la conexión", e);
            }
        }
    }
    
    /**
     * Verifica si hay una conexión activa
     * @return true si la conexión está activa
     */
    public static boolean isConectado() {
        try {
            return conexion != null && !conexion.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}


