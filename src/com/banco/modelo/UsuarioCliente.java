/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.banco.modelo;

/**
 *
 * @author Windows
 */
public class UsuarioCliente extends Usuario {
    private Cliente cliente;

    public UsuarioCliente(String nombreUsuario, String contraseña, Cliente cliente) {
        super(nombreUsuario, contraseña);

        if (cliente == null) {
            throw new IllegalArgumentException("El usuario cliente debe estar asociado a un cliente real.");
        }

        this.cliente = cliente;
        this.personaAsociada = cliente;
    }

    public Cliente getCliente() {
        return cliente;
    }
    
    public Cuenta getCuenta() {
        if (cliente.getCuentas().isEmpty()) {
            return null;
        }
        return cliente.getCuentas().get(0);
    }

    @Override
    public void mostrarPermisos() {
        System.out.println("Permisos de CLIENTE:");
        System.out.println("- Registrar citas.");
        System.out.println("- Consultar citas.");
        System.out.println("- Crear cuenta.");
    }
}