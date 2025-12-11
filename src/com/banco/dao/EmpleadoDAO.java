package com.banco.dao;

import com.banco.modelo.Empleado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDAO {
    private Connection conexion;
    
    public EmpleadoDAO(Connection conexion) {
        this.conexion = conexion;
    }
    
    // Obtener todos los empleados
    public List<Empleado> obtenerTodosEmpleados() throws SQLException {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM empleados";
        
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Empleado empleado = new Empleado(
                    rs.getString("id_empleado"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email"),
                    rs.getString("cargo")
                );
                empleados.add(empleado);
            }
        }
        return empleados;
    }
    
    // Buscar empleado por DNI
    public Empleado buscarEmpleadoPorDNI(String dni) throws SQLException {
        String sql = "SELECT * FROM empleados WHERE id_empleado = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Empleado(
                    rs.getString("id_empleado"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email"),
                    rs.getString("cargo")
                );
            }
        }
        return null;
    }
    
    // Buscar empleado por ID (alias)
    public Empleado buscarEmpleadoPorId(String idEmpleado) throws SQLException {
        return buscarEmpleadoPorDNI(idEmpleado);
    }
    
    // Agregar un nuevo empleado
    public boolean agregarEmpleado(Empleado empleado) throws SQLException {
        String sql = "INSERT INTO empleados (id_empleado, nombre, direccion, telefono, email, cargo) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, empleado.getIdEmpleado());
            pstmt.setString(2, empleado.getNombre());
            pstmt.setString(3, empleado.getDireccion());
            pstmt.setString(4, empleado.getTelefono());
            pstmt.setString(5, empleado.getEmail());
            pstmt.setString(6, empleado.getCargo());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Actualizar un empleado existente
    public boolean actualizarEmpleado(Empleado empleado) throws SQLException {
        String sql = "UPDATE empleados SET nombre = ?, direccion = ?, telefono = ?, email = ?, cargo = ? WHERE id_empleado = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, empleado.getNombre());
            pstmt.setString(2, empleado.getDireccion());
            pstmt.setString(3, empleado.getTelefono());
            pstmt.setString(4, empleado.getEmail());
            pstmt.setString(5, empleado.getCargo());
            pstmt.setString(6, empleado.getIdEmpleado());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Eliminar un empleado
    public boolean eliminarEmpleado(String idEmpleado) throws SQLException {
        String sql = "DELETE FROM empleados WHERE id_empleado = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idEmpleado);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public List<Empleado> listarEmpleados() {
        List<Empleado> empleados = new ArrayList<>();
        String sql = "SELECT * FROM empleados";

        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Empleado e = new Empleado(
                    rs.getString("dni"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email"),
                    rs.getString("id_empleado"),
                    rs.getString("cargo")
                );

                empleados.add(e);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return empleados;
    }
    
}