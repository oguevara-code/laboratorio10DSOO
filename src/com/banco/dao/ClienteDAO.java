package com.banco.dao;

import com.banco.modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {
    private Connection conexion;
    
    public ClienteDAO(Connection conexion) {
        this.conexion = conexion;
    }
    
    // Obtener todos los clientes
    public List<Cliente> obtenerTodosClientes() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes";
        
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Cliente cliente = new Cliente(
                    rs.getString("id_cliente"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email")
                );
                clientes.add(cliente);
            }
        }
        return clientes;
    }
    
    // Buscar cliente por DNI/ID
    public Cliente buscarClientePorDNI(String dni) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE id_cliente = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, dni);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Cliente(
                    rs.getString("id_cliente"),
                    rs.getString("nombre"),
                    rs.getString("direccion"),
                    rs.getString("telefono"),
                    rs.getString("email")
                );
            }
        }
        return null;
    }
    
    // Buscar cliente por ID (alias del método anterior)
    public Cliente buscarClientePorId(String idCliente) throws SQLException {
        return buscarClientePorDNI(idCliente);
    }
    
    // Agregar un nuevo cliente
    public boolean agregarCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (id_cliente, nombre, direccion, telefono, email) VALUES (?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getIdCliente());
            pstmt.setString(2, cliente.getNombre());
            pstmt.setString(3, cliente.getDireccion());
            pstmt.setString(4, cliente.getTelefono());
            pstmt.setString(5, cliente.getEmail());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Actualizar un cliente existente
    public boolean actualizarCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nombre = ?, direccion = ?, telefono = ?, email = ? WHERE id_cliente = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, cliente.getNombre());
            pstmt.setString(2, cliente.getDireccion());
            pstmt.setString(3, cliente.getTelefono());
            pstmt.setString(4, cliente.getEmail());
            pstmt.setString(5, cliente.getIdCliente());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Eliminar un cliente
    public boolean eliminarCliente(String idCliente) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idCliente);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public List<Cliente> listarClientes() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM clientes";

        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente(
                rs.getString("dni"),
                rs.getString("nombre"),
                rs.getString("direccion"),
                rs.getString("telefono"),
                rs.getString("email"),
                rs.getString("id_cliente"));

                clientes.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return clientes;
    }
    
    
}