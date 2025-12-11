/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.modelo;

/**
 *
 * @author Windows
 */
import java.util.ArrayList;

public class Cliente extends Persona {

    private static final String PREFIJO_ID = "CL-";
    private static int contadorClientes = 0;
    private String idCliente; // ID interno del cliente (CL-XXXX)
    private ArrayList<Cuenta> cuentas;

    // EL CONSTRUCTOR DEBE REFLEJAR EL CAMPO 'IDENTIFICACION' QUE ES EL DNI
    // El 'idCliente' es el último argumento.
    
    public Cliente(String dni, String nombre, String direccion, 
               String telefono, String email) {

        super(dni, nombre, direccion, telefono, email); 
        this.idCliente = generarNuevoIdCliente(); // Se genera automáticamente
        this.cuentas = new ArrayList<>();
    }
    
    public Cliente(String dni, String nombre, String direccion, 
               String telefono, String email, String idCliente) {

        super(dni, nombre, direccion, telefono, email); 
        this.idCliente = idCliente; // Usa el valor de la BD
        this.cuentas = new ArrayList<>();
    }

    // Getters

    public ArrayList<Cuenta> getCuentas() {
        return cuentas;
    }
    
    @Override // Asegúrate de usar @Override si Persona.getIdentificacion() es abstracto
    public String getIdentificacion() {
        // 🛑 CAMBIO CLAVE: Retorna el ID autogenerado, no el DNI de la superclase
        return this.idCliente; 
    }

    public String getIdCliente() { return idCliente; }
    
    
    public Cuenta getCuenta() {
        if (cuentas == null || cuentas.isEmpty()) {
            return null;
        }
        return cuentas.get(0);
    }
    

    //Setters

    public void setIdCliente(String idCliente) {
        if (!Validaciones.validarCodigoCliente(idCliente)) {
            throw new IllegalArgumentException("ID de cliente inválido. Formato CL-XXXX");
        }
        this.idCliente = idCliente;
    }
    
    public void agregarCuenta(Cuenta cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta no puede ser nula.");
        }
        cuentas.add(cuenta);
    }
    
    public float getSaldoTotal() {
        float total = 0;
        for (Cuenta c : cuentas) total += c.getSaldo();
        return Math.round(total * 100) / 100f;
    }

    public void mostrarResumenCuentas() {
        System.out.println("\n--- CUENTAS DEL CLIENTE " + nombre + " ---");
        if (cuentas.isEmpty()) {
            System.out.println("Este cliente no tiene cuentas registradas.");
            return;
        }
        for (Cuenta c : cuentas) {
            System.out.println(c.getNumero() + " - Saldo: S/ " + c.getSaldo());
        }
    }
    
    private static synchronized String generarNuevoIdCliente() {
        // Incrementa el contador antes de usarlo
        contadorClientes++; 
        // Formato: PREFIJO_ID (CL-) + número formateado a 4 dígitos (0001)
        return PREFIJO_ID + String.format("%04d", contadorClientes); 
    }
}
