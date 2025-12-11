package com.banco.dao;

import com.banco.modelo.Atencion;
import com.banco.modelo.Cliente;
import com.banco.modelo.Empleado;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AtencionDAO {
    private Connection conexion;
    private ClienteDAO clienteDAO;
    private EmpleadoDAO empleadoDAO;
    
    public AtencionDAO(Connection conexion) {
        this.conexion = conexion;
        this.clienteDAO = new ClienteDAO(conexion);
        this.empleadoDAO = new EmpleadoDAO(conexion);
    }
    
    // Obtener todas las atenciones/citas
    public List<Atencion> obtenerTodasAtenciones() throws SQLException {
        List<Atencion> atenciones = new ArrayList<>();
        String sql = "SELECT * FROM atenciones ORDER BY fecha_hora DESC";
        
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Atencion atencion = construirAtencion(rs);
                if (atencion != null) {
                    atenciones.add(atencion);
                }
            }
        }
        return atenciones;
    }
    
    // Buscar atención por ID
    public Atencion buscarAtencionPorId(String idAtencion) throws SQLException {
        String sql = "SELECT * FROM atenciones WHERE id_atencion = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idAtencion);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return construirAtencion(rs);
            }
        }
        return null;
    }
    
    // Obtener citas de un cliente específico
    public List<Atencion> obtenerCitasPorCliente(String idCliente) throws SQLException {
        List<Atencion> atenciones = new ArrayList<>();
        String sql = "SELECT * FROM atenciones WHERE id_cliente = ? ORDER BY fecha_hora DESC";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idCliente);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Atencion atencion = construirAtencion(rs);
                if (atencion != null) {
                    atenciones.add(atencion);
                }
            }
        }
        return atenciones;
    }
    
    // Obtener citas de un empleado específico
    public List<Atencion> obtenerCitasPorEmpleado(String idEmpleado) throws SQLException {
        List<Atencion> atenciones = new ArrayList<>();
        String sql = "SELECT * FROM atenciones WHERE id_empleado = ? ORDER BY fecha_hora DESC";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idEmpleado);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Atencion atencion = construirAtencion(rs);
                if (atencion != null) {
                    atenciones.add(atencion);
                }
            }
        }
        return atenciones;
    }
    
    // Agregar una nueva atención
    public boolean agregarAtencion(Atencion atencion) throws SQLException {
        String sql = "INSERT INTO atenciones (id_atencion, id_cliente, id_empleado, motivo, fecha_hora, estado, atendido, notas) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, atencion.getId());
            pstmt.setString(2, atencion.getCliente().getIdCliente());
            pstmt.setString(3, atencion.getEmpleado().getIdEmpleado());
            pstmt.setString(4, atencion.getMotivo());
            pstmt.setTimestamp(5, Timestamp.valueOf(atencion.getFechaHora()));
            pstmt.setString(6, atencion.getEstado());
            pstmt.setBoolean(7, atencion.isAtendido());
            pstmt.setString(8, atencion.getNotas());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Actualizar una atención existente
    public boolean actualizarAtencion(Atencion atencion) throws SQLException {
        String sql = "UPDATE atenciones SET motivo = ?, fecha_hora = ?, estado = ?, atendido = ?, notas = ? WHERE id_atencion = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, atencion.getMotivo());
            pstmt.setTimestamp(2, Timestamp.valueOf(atencion.getFechaHora()));
            pstmt.setString(3, atencion.getEstado());
            pstmt.setBoolean(4, atencion.isAtendido());
            pstmt.setString(5, atencion.getNotas());
            pstmt.setString(6, atencion.getId());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Eliminar una atención
    public boolean eliminarAtencion(String idAtencion) throws SQLException {
        String sql = "DELETE FROM atenciones WHERE id_atencion = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idAtencion);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Método auxiliar para construir objetos Atencion desde ResultSet
    private Atencion construirAtencion(ResultSet rs) throws SQLException {
        String idAtencion = rs.getString("id_atencion");
        String idCliente = rs.getString("id_cliente");
        String idEmpleado = rs.getString("id_empleado");
        String motivo = rs.getString("motivo");
        Timestamp fechaHora = rs.getTimestamp("fecha_hora");
        String estado = rs.getString("estado");
        boolean atendido = rs.getBoolean("atendido");
        String notas = rs.getString("notas");
        
        Cliente cliente = clienteDAO.buscarClientePorId(idCliente);
        Empleado empleado = empleadoDAO.buscarEmpleadoPorDNI(idEmpleado);
        
        if (cliente != null && empleado != null) {
            Atencion atencion;
            if (fechaHora != null) {
                atencion = new Atencion(cliente, motivo, empleado, fechaHora.toLocalDateTime());
            } else {
                atencion = new Atencion(cliente, motivo, empleado);
            }
            
            // Configurar los demás atributos
            atencion.setEstado(estado);
            atencion.setAtendido(atendido);
            if (notas != null) {
                atencion.setNotas(notas);
            }
            
            return atencion;
        }
        return null;
    }
}