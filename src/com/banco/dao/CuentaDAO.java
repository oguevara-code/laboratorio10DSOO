package com.banco.dao;

import com.banco.modelo.Cliente;
import com.banco.modelo.Cuenta;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CuentaDAO {
    private Connection conexion;
    private ClienteDAO clienteDAO;
    
    public CuentaDAO(Connection conexion) {
        this.conexion = conexion;
        this.clienteDAO = new ClienteDAO(conexion);
    }
    
    // Obtener todas las cuentas
    public List<Cuenta> obtenerTodasCuentas() throws SQLException {
        List<Cuenta> cuentas = new ArrayList<>();
        String sql = "SELECT * FROM cuentas";
        
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                String numeroCuenta = rs.getString("numero_cuenta");
                String tipo = rs.getString("tipo_cuenta");
                float saldo = rs.getFloat("saldo");
                
                ArrayList<Cliente> titulares = obtenerTitularesCuenta(numeroCuenta);
                
                Cuenta cuenta = new Cuenta(numeroCuenta, tipo, saldo, titulares);
                cuentas.add(cuenta);
            }
        }
        return cuentas;
    }
    
    // Buscar cuenta por número
    public Cuenta buscarCuenta(String numeroCuenta) throws SQLException {
        String sql = "SELECT * FROM cuentas WHERE numero_cuenta = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, numeroCuenta);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                String tipo = rs.getString("tipo_cuenta");
                float saldo = rs.getFloat("saldo");
                
                ArrayList<Cliente> titulares = obtenerTitularesCuenta(numeroCuenta);
                
                return new Cuenta(numeroCuenta, tipo, saldo, titulares);
            }
        }
        return null;
    }
    
    // Obtener cuentas de un cliente específico
    public List<Cuenta> obtenerCuentasPorCliente(String idCliente) throws SQLException {
        List<Cuenta> cuentas = new ArrayList<>();
        String sql = "SELECT c.* FROM cuentas c " +
                     "INNER JOIN cuenta_titulares ct ON c.numero_cuenta = ct.numero_cuenta " +
                     "WHERE ct.id_cliente = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, idCliente);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                String numeroCuenta = rs.getString("numero_cuenta");
                String tipo = rs.getString("tipo_cuenta");
                float saldo = rs.getFloat("saldo");
                
                ArrayList<Cliente> titulares = obtenerTitularesCuenta(numeroCuenta);
                
                Cuenta cuenta = new Cuenta(numeroCuenta, tipo, saldo, titulares);
                cuentas.add(cuenta);
            }
        }
        return cuentas;
    }
    
    // Obtener titulares de una cuenta
    public ArrayList<Cliente> obtenerTitularesCuenta(String numeroCuenta) throws SQLException {
        ArrayList<Cliente> titulares = new ArrayList<>();
        String sql = "SELECT id_cliente FROM cuenta_titulares WHERE numero_cuenta = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, numeroCuenta);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                String idCliente = rs.getString("id_cliente");
                Cliente cliente = clienteDAO.buscarClientePorId(idCliente);
                if (cliente != null) {
                    titulares.add(cliente);
                }
            }
        }
        return titulares;
    }
    
    // Agregar una nueva cuenta
    public boolean agregarCuenta(Cuenta cuenta) throws SQLException {
        String sql = "INSERT INTO cuentas (numero_cuenta, tipo_cuenta, saldo) VALUES (?, ?, ?)";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, cuenta.getNumero());
            pstmt.setString(2, cuenta.getTipo());
            pstmt.setFloat(3, cuenta.getSaldo());
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Agregar titular a una cuenta
    public boolean agregarTitularCuenta(String numeroCuenta, String idCliente) throws SQLException {
        String sql = "INSERT INTO cuenta_titulares (numero_cuenta, id_cliente) VALUES (?, ?)";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, numeroCuenta);
            pstmt.setString(2, idCliente);
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Actualizar saldo de cuenta
    public boolean actualizarSaldo(String numeroCuenta, float nuevoSaldo) throws SQLException {
        String sql = "UPDATE cuentas SET saldo = ? WHERE numero_cuenta = ?";
        
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setFloat(1, nuevoSaldo);
            pstmt.setString(2, numeroCuenta);
            
            return pstmt.executeUpdate() > 0;
        }
    }
    
    // Eliminar una cuenta
    public boolean eliminarCuenta(String numeroCuenta) throws SQLException {
        // Primero eliminar las relaciones de titulares
        String sqlTitulares = "DELETE FROM cuenta_titulares WHERE numero_cuenta = ?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sqlTitulares)) {
            pstmt.setString(1, numeroCuenta);
            pstmt.executeUpdate();
        }
        
        // Luego eliminar la cuenta
        String sql = "DELETE FROM cuentas WHERE numero_cuenta = ?";
        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            pstmt.setString(1, numeroCuenta);
            return pstmt.executeUpdate() > 0;
        }
    }
    
    public List<Cuenta> listarCuentas() {
        List<Cuenta> cuentas = new ArrayList<>();
        String sql = "SELECT * FROM cuentas";

        try (PreparedStatement stmt = conexion.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                String numero = rs.getString("numero_cuenta");
                String tipo = rs.getString("tipo_cuenta");
                float saldo = rs.getFloat("saldo");

                ArrayList<Cliente> titulares = obtenerTitularesCuenta(numero);

                Cuenta cuenta = new Cuenta(numero, tipo, saldo, titulares);
                cuentas.add(cuenta);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cuentas;
    }
}