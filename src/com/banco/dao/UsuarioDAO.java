package com.banco.dao;

import com.banco.modelo.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    private Connection conexion;
    private ClienteDAO clienteDAO;
    private EmpleadoDAO empleadoDAO;
    
    public UsuarioDAO(Connection conexion) {
        this.conexion = conexion;
        this.clienteDAO = new ClienteDAO(conexion);
        this.empleadoDAO = new EmpleadoDAO(conexion);
    }
    
    // Obtener todos los usuarios
    public List<Usuario> obtenerTodosUsuarios() throws SQLException {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Usuario usuario = construirUsuario(rs);
                if (usuario != null) {
                    usuarios.add(usuario);
                }
            }
        }
        return usuarios;
    }
    
    // Buscar usuario por nombre de usuario
    public Usuario buscarUsuario(String nombreUsuario) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE nombre_usuario = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, nombreUsuario);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return construirUsuario(rs);
            }
        }
        return null;
    }
    
    // Buscar usuario por persona asociada
    public Usuario buscarUsuarioPorPersona(String idPersona, String tipoUsuario) throws SQLException {
        // Adaptamos tipoUsuario a mayúsculas para que coincida con el ENUM de SQL
        String tipoUsuarioSQL = tipoUsuario.toUpperCase(); 
        
        String sql = "SELECT * FROM usuarios WHERE id_persona = ? AND tipo_usuario = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idPersona);
            pstmt.setString(2, tipoUsuarioSQL); // Usamos el valor en mayúsculas
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return construirUsuario(rs);
            }
        }
        return null;
    }
    
    // Agregar un nuevo usuario
    public boolean agregarUsuario(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuarios (nombre_usuario, contrasena, tipo_usuario, id_persona) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, usuario.getNombreUsuario());
            // NOTA: La contraseña debe ser hasheada antes de llamar a este método.
            pstmt.setString(2, usuario.getContrasena()); 
            
            String tipoUsuario = "";
            String idPersona = "";
            
            // Asignar el tipo de usuario y el ID de la persona asociada.
            if (usuario instanceof UsuarioCliente) {
                tipoUsuario = "CLIENTE";
                // Usamos getIdCliente() del objeto Cliente asociado
                idPersona = ((UsuarioCliente) usuario).getCliente().getIdCliente(); 
            } else if (usuario instanceof UsuarioAdministrador) {
                tipoUsuario = "ADMIN";
                // Usamos getIdEmpleado() del objeto Empleado asociado
                idPersona = ((UsuarioAdministrador) usuario).getEmpleado().getIdEmpleado();
            } else if (usuario instanceof UsuarioEmpleado) {
                tipoUsuario = "EMPLEADO";
                // Usamos getIdEmpleado() del objeto Empleado asociado
                idPersona = ((UsuarioEmpleado) usuario).getEmpleado().getIdEmpleado();
            } else {
                 throw new IllegalArgumentException("Tipo de Usuario no reconocido para persistencia.");
            }
            
            pstmt.setString(3, tipoUsuario);
            pstmt.setString(4, idPersona);
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Actualizar un usuario existente
    public boolean actualizarUsuario(Usuario usuario) throws SQLException {
        // La actualización aquí sólo cambia nombre y contraseña, asumiendo nombre_usuario es la clave
        String sql = "UPDATE usuarios SET contrasena = ? WHERE nombre_usuario = ?"; 
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            // Nota: Si el nombre_usuario también puede cambiar, la cláusula WHERE debe usar el nombre_usuario antiguo.
            pstmt.setString(1, usuario.getContrasena());
            pstmt.setString(2, usuario.getNombreUsuario());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Eliminar un usuario
    public boolean eliminarUsuario(String nombreUsuario) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE nombre_usuario = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, nombreUsuario);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Método auxiliar para construir objetos Usuario desde ResultSet
    private Usuario construirUsuario(ResultSet rs) throws SQLException {
        String tipo = rs.getString("tipo_usuario"); // Valor será 'CLIENTE', 'EMPLEADO', 'ADMIN'
        String nombreUsuario = rs.getString("nombre_usuario");
        String contrasena = rs.getString("contrasena");
        String idPersona = rs.getString("id_persona"); // CL-XXXX o EM-XXXX
        
        switch (tipo) {
            case "CLIENTE":
                // ASUMIDO: ClienteDAO tiene buscarClientePorId que usa CL-XXXX
                Cliente cliente = clienteDAO.buscarClientePorId(idPersona); 
                if (cliente != null) {
                    return new UsuarioCliente(nombreUsuario, contrasena, cliente);
                }
                break;
                
            case "EMPLEADO": // Incluye a los cajeros, etc.
                // CORRECCIÓN CLAVE: Buscar por ID de Empleado (EM-XXXX), no por DNI
                Empleado empleado = empleadoDAO.buscarEmpleadoPorId(idPersona); 
                if (empleado != null) {
                    return new UsuarioEmpleado(nombreUsuario, contrasena, empleado);
                }
                break;
                
            case "ADMIN":
                // CORRECCIÓN CLAVE: Buscar por ID de Empleado (EM-XXXX), no por DNI
                Empleado admin = empleadoDAO.buscarEmpleadoPorId(idPersona); 
                if (admin != null) {
                    return new UsuarioAdministrador(nombreUsuario, contrasena, admin);
                }
                break;
        }
        return null; // Si no se encuentra la persona asociada o el tipo es inválido
    }
    
    public List<Usuario> listarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                String tipo = rs.getString("tipo_usuario"); // cliente, empleado, admin
                String usuario = rs.getString("nombre_usuario");
                String contrasena = rs.getString("contrasena");
                String idPersona = rs.getString("id_persona"); // referencia a cliente o empleado

                switch (tipo.toLowerCase()) {
                    case "cliente":
                        Cliente c = clienteDAO.buscarClientePorId(idPersona);
                        if (c != null) usuarios.add(new UsuarioCliente(usuario, contrasena, c));
                        break;

                    case "empleado":
                        Empleado e = empleadoDAO.buscarEmpleadoPorId(idPersona);
                        if (e != null) usuarios.add(new UsuarioEmpleado(usuario, contrasena, e));
                        break;

                    case "admin":
                        Empleado admin = empleadoDAO.buscarEmpleadoPorId(idPersona);
                        if (admin != null) usuarios.add(new UsuarioAdministrador(usuario, contrasena, admin));
                        break;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }
    
    
}