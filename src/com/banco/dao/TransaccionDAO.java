package com.banco.dao;

import com.banco.modelo.Transaccion;
import com.banco.modelo.Cuenta;
import com.banco.modelo.Cliente;
import com.banco.modelo.Empleado;
import com.banco.modelo.Deposito;
import com.banco.modelo.Retiro;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransaccionDAO {
    private Connection conexion;
    private CuentaDAO cuentaDAO;
    
    public TransaccionDAO(Connection conexion) {
        this.conexion = conexion;
        this.cuentaDAO = new CuentaDAO(conexion);
    }
    
    // Obtener todas las transacciones
    public List<Transaccion> obtenerTodasTransacciones() throws SQLException {
        List<Transaccion> transacciones = new ArrayList<>();
        String sql = "SELECT * FROM transacciones ORDER BY fecha_hora DESC";
        
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Transaccion transaccion = construirTransaccion(rs);
                if (transaccion != null) {
                    transacciones.add(transaccion);
                }
            }
        }
        return transacciones;
    }
    
    // Obtener transacciones de una cuenta específica
    public List<Transaccion> obtenerTransaccionesPorCuenta(String numeroCuenta) throws SQLException {
        List<Transaccion> transacciones = new ArrayList<>();
        String sql = "SELECT * FROM transacciones WHERE numero_cuenta = ? ORDER BY fecha_hora DESC";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, numeroCuenta);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Transaccion transaccion = construirTransaccion(rs);
                if (transaccion != null) {
                    transacciones.add(transaccion);
                }
            }
        }
        return transacciones;
    }
    
    // Buscar transacción por ID
    public Transaccion buscarTransaccionPorId(String idTransaccion) throws SQLException {
        String sql = "SELECT * FROM transacciones WHERE id_transaccion = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idTransaccion);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return construirTransaccion(rs);
            }
        }
        return null;
    }
    
    // Agregar una nueva transacción
    public boolean agregarTransaccion(Transaccion transaccion) throws SQLException {
        String sql = "INSERT INTO transacciones (id_transaccion, numero_cuenta, tipo_transaccion, monto, fecha_hora, descripcion) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, transaccion.getId());
            pstmt.setString(2, transaccion.getCuenta().getNumero());
            pstmt.setString(3, transaccion.getTipoTransaccion());
            pstmt.setFloat(4, transaccion.getMonto());
            pstmt.setTimestamp(5, Timestamp.valueOf(transaccion.getFechaHora()));
            pstmt.setString(6, transaccion.getDescripcion());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Eliminar una transacción
    public boolean eliminarTransaccion(String idTransaccion) throws SQLException {
        String sql = "DELETE FROM transacciones WHERE id_transaccion = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idTransaccion);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Método auxiliar para construir objetos Transaccion desde ResultSet
    private Transaccion construirTransaccion(ResultSet rs) throws SQLException {

        // 1. RECUPERAR CAMPOS DE LA TABLA
        String idTransaccion = rs.getString("id_transaccion");
        String numeroCuenta = rs.getString("numero_cuenta");
        String tipoTransaccion = rs.getString("tipo_transaccion");
        float monto = rs.getFloat("monto");
        LocalDateTime fecha = rs.getTimestamp("fecha_hora").toLocalDateTime();
        String descripcion = rs.getString("descripcion");
        String idEmpleado = rs.getString("id_empleado");

        // 2. ENTIDADES RELACIONADAS
        Cuenta cuenta = cuentaDAO.buscarCuenta(numeroCuenta);

        if (cuenta == null) {
            throw new SQLException("La cuenta " + numeroCuenta + " no existe en el sistema.");
        }

        Cliente cliente = cuenta.getTitulares().get(0);

        Empleado empleado = null;
        // Si deseas activar la lógica:
        // if (idEmpleado != null) empleado = empleadoDAO.buscarEmpleado(idEmpleado);

        // 3. CONSTRUCCIÓN CORRECTA DE OBJETO CON FECHA REAL DE BD
        switch (tipoTransaccion.toUpperCase()) {

            case "DEPOSITO":
                return new Deposito(
                    idTransaccion,
                    monto,
                    fecha,
                    cuenta,
                    cliente,
                    empleado,
                    tipoTransaccion,
                    descripcion
                );

            case "RETIRO":
                return new Retiro(
                    idTransaccion,
                    monto,
                    fecha,
                    cuenta,
                    cliente,
                    empleado,
                    tipoTransaccion,
                    descripcion
                );

            default:
                throw new SQLException("Tipo de transacción desconocido: " + tipoTransaccion);
        }
    }
}