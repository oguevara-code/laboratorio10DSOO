/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.modelo;

import java.time.LocalDateTime;

/**
 *
 * @author Windows
 */
import java.time.LocalDateTime;

public class Atencion {

    private String id;
    private LocalDateTime fechaHora;
    private Cliente cliente;
    private Empleado empleado;
    private String motivo;
    private String notas = "";
    private boolean atendido;
    private String estado;

    public Atencion(Cliente cliente, String motivo, Empleado empleado, LocalDateTime fechaHora) {

        if (cliente == null) {
            throw new IllegalArgumentException("La atención debe tener un cliente.");
        }

        if (empleado == null) {
            throw new IllegalArgumentException("La atención debe asignarse a un empleado.");
        }

        // Usando tu método correcto
        if (Validaciones.esTextoVacio(motivo) || motivo.length() < 3) {
            throw new IllegalArgumentException("El motivo debe contener al menos 3 caracteres.");
        }

        this.id = generarId();
        this.fechaHora = fechaHora;
        this.cliente = cliente;
        this.empleado = empleado;
        this.motivo = motivo.trim();
        this.atendido = false;
    }
    
    public Atencion(Cliente cliente, String motivo, Empleado empleado) {
        // Llama al constructor original (con 4 parámetros)
        this(cliente, motivo, empleado, LocalDateTime.now()); 
    }

    private String generarId() {
        int num = (int) (Math.random() * 9000 + 1000);
        return "AT-" + num;
    }

    public String getId() { return id; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public Cliente getCliente() { return cliente; }
    public Empleado getEmpleado() { return empleado; }
    public String getMotivo() { return motivo; }
    public String getNotas() { return notas; }
    public String getEstado() {
    return estado;
}

    public boolean isAtendido() {
    return atendido;
    }

    public void setAtendido(boolean atendido) {
        this.atendido = atendido;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public void setNotas(String notas) {
        this.notas = notas;
    }

    public void agregarNota(String nota) {
        if (Validaciones.esTextoVacio(nota)) {
            throw new IllegalArgumentException("La nota no puede estar vacía.");
        }
        if (nota.length() > 200) {
            throw new IllegalArgumentException("La nota no puede exceder los 200 caracteres.");
        }

    notas += nota.trim() + "\n";
    }
}