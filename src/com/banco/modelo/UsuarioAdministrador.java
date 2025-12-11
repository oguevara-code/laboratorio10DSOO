/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.modelo;

/**
 *
 * @author Windows
 */
public class UsuarioAdministrador extends Usuario {
    
    private final Empleado administrador;
    private Empleado empleadoAsociado;

    public UsuarioAdministrador(String nombreUsuario, String contraseña, Empleado administrador) {
        super(nombreUsuario, contraseña);
        this.administrador = administrador;
        this.personaAsociada = administrador;
    }
    
    @Override
    public Persona getPersonaAsociada() {
        // Devuelve la Persona asociada al objeto Empleado/Administrador
        return this.administrador.getPersona(); 
    }
    
    public Empleado getAdministrador() {
        return administrador;
    }
    
    public Empleado getEmpleado() {
        return empleadoAsociado;
    }

    @Override
    public void mostrarPermisos() {
        System.out.println("Permisos de ADMINISTRADOR:");
        System.out.println("- Crear usuarios.");
        System.out.println("- Modificar usuarios.");
        System.out.println("- Eliminar usuarios.");
        System.out.println("- Gestionar todas las citas del sistema.");
        System.out.println("- Acceso completo al sistema.");
    }
}