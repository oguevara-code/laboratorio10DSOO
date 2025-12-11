/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.modelo;

/**
 *
 * @author Windows
 */
import java.time.LocalDateTime;

public abstract class Transaccion {

    protected String id;
    protected LocalDateTime fechaHora;
    protected float monto;
    protected boolean atendidoPorEmpleado;
    protected Empleado empleado;
    protected Cuenta cuenta;
    protected Cliente cliente;
    protected String tipoTransaccion;
    protected String descripcion;

    public Transaccion() {
        this.fechaHora = LocalDateTime.now();
    }

    public Transaccion(String id, float monto, Cuenta cuenta, Cliente cliente, Empleado empleado) {

        if (!Validaciones.validarConRegex(id, "^TRX-\\d{4}$")) {
            throw new IllegalArgumentException("ID de transacción inválido. Formato requerido: TRX-XXXX");
        }

        if (!Validaciones.validarMonto(monto)) {
            throw new IllegalArgumentException("Monto inválido. Debe ser mayor a 0.");
        }

        if (cuenta == null) {
            throw new IllegalArgumentException("La transacción debe estar asociada a una cuenta.");
        }

        if (cliente == null) {
            throw new IllegalArgumentException("La transacción debe tener un cliente.");
        }

        this.id = id;
        this.monto = monto;
        this.cuenta = cuenta;
        this.cliente = cliente;
        this.empleado = empleado;
        this.atendidoPorEmpleado = (empleado != null);
        this.fechaHora = LocalDateTime.now();
    }
    
    public Transaccion(String id, float monto, LocalDateTime fechaHoraBD,
                   Cuenta cuenta, Cliente cliente, Empleado empleado,
                   String tipoTransaccion, String descripcion) {

        this.id = id;
        this.monto = monto;
        this.cuenta = cuenta;
        this.cliente = cliente;
        this.empleado = empleado;
        this.atendidoPorEmpleado = (empleado != null);

        this.fechaHora = fechaHoraBD; // ← ¡Aquí sí usamos la fecha REAL de la BD!

        this.tipoTransaccion = tipoTransaccion;
        this.descripcion = descripcion;
    }
    
    
    
    public Transaccion(String id, float monto, Cuenta cuenta, Cliente cliente, Empleado empleado, 
                   String tipoTransaccion, String descripcion) {

        // (Validaciones de formato de ID y monto se mantienen aquí)
        if (!Validaciones.validarConRegex(id, "^TRX-\\d{4}$")) {
            throw new IllegalArgumentException("ID de transacción inválido. Formato requerido: TRX-XXXX");
        }

        if (!Validaciones.validarMonto(monto)) {
            throw new IllegalArgumentException("Monto inválido. Debe ser mayor a 0.");
        }

        if (cuenta == null) {
            throw new IllegalArgumentException("La transacción debe estar asociada a una cuenta.");
        }

        if (cliente == null) {
            throw new IllegalArgumentException("La transacción debe tener un cliente.");
        }

        // Asignación de todos los atributos
        this.id = id;
        this.monto = monto;
        this.cuenta = cuenta;
        this.cliente = cliente;
        this.empleado = empleado;
        this.atendidoPorEmpleado = (empleado != null);
        this.fechaHora = LocalDateTime.now(); // O usa la fecha/hora del DAO si la transacción viene de la BD

        // Atributos nuevos
        this.tipoTransaccion = tipoTransaccion;
        this.descripcion = descripcion; 
    }

    // Getters
    public String getId() { return id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public float getMonto() { return monto; }
    public boolean getAtendidoPorEmpleado() { return atendidoPorEmpleado; }
    public Empleado getEmpleado() { return empleado; }
    public Cuenta getCuenta() { return cuenta; }
    public Cliente getCliente() { return cliente; }
    public String getTipoTransaccion() { 
        return tipoTransaccion; 
    }
    public String getDescripcion() { 
        return descripcion; 
    }

    public String getResumen() {
        return "ID: " + id +
                "\nFecha: " + fechaHora +
                "\nMonto: S/ " + monto +
                "\nEmpleado: " + (empleado != null ? empleado.getNombre() : "No Aplica") +
                "\nCliente: " + cliente.getNombre() +
                "\nCuenta: " + cuenta.getNumero();
    }

    // 👇 MÉTODO ABSTRACTO
    public abstract boolean procesar();

}
