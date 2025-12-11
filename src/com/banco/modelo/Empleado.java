/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.modelo;

/**
 *
 * @author Windows
 */
public class Empleado extends Persona {

    private static final String PREFIJO_ID = "EM-";
    private static int contadorEmpleados = 0;
    private String idEmpleado;
    private String cargo;

    public Empleado(String dni, String nombre, String direccion, String telefono, String email,
                    String cargo) {

        super(dni, nombre, direccion, telefono, email);

        if (Validaciones.esTextoVacio(cargo)) {
            throw new IllegalArgumentException("El cargo no puede estar vacío.");
        }

        this.idEmpleado = generarNuevoIdEmpleado();
        this.cargo = cargo;
    }
    
    public Empleado(String dni, String nombre, String direccion, 
                String telefono, String email, String idEmpleado, String cargo) {

        super(dni, nombre, direccion, telefono, email);

        this.idEmpleado = idEmpleado;  // viene desde la BD
        this.cargo = cargo;
    }
    
    private static synchronized String generarNuevoIdEmpleado() {
        contadorEmpleados++; 
        // Formato: PREFIJO_ID (EM-) + número formateado a 4 dígitos (0001)
        return PREFIJO_ID + String.format("%04d", contadorEmpleados); 
    }

    //Getters

    public String getIdEmpleado() { return idEmpleado; }
    public String getCargo() { return cargo; }
    @Override
    public String getIdentificacion() {
        return idEmpleado;
    }
    
    public Persona getPersona() {
        return (Persona) this; }

    //Setters 

    public void setIdEmpleado(String idEmpleado) {
        if (!Validaciones.validarCodigoEmpleado(idEmpleado)) {
            throw new IllegalArgumentException("Formato de ID inválido. Se requiere: EM-XXXX");
        }
        this.idEmpleado = idEmpleado;
    }

    public void setCargo(String cargo) {
        if (Validaciones.esTextoVacio(cargo)) {
            throw new IllegalArgumentException("El cargo no puede estar vacío.");
        }
        this.cargo = cargo;
    }

    public Deposito registrarDeposito(Cuenta cuenta, float monto, Cliente cliente) {
        return new Deposito(monto, cuenta, cliente, this);
    }

    public Retiro registrarRetiro(Cuenta cuenta, float monto, Cliente cliente) {
        return new Retiro(monto, cuenta, cliente, this);
    }
}