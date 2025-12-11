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
public class Retiro extends Transaccion {

    public Retiro(float monto, Cuenta cuenta, Cliente cliente, Empleado empleado) {
        super(
                generarId(),  
                monto,
                cuenta,
                cliente,
                empleado
        );

        if (!cuenta.debitar(monto, this)) {
        throw new IllegalArgumentException("Saldo insuficiente para retiro.");
        }
    }
    
    public Retiro(String id, float monto, LocalDateTime fechaHora,
              Cuenta cuenta, Cliente cliente, Empleado empleado,
              String tipoTransaccion, String descripcion) {

        super(id, monto, fechaHora, cuenta, cliente, empleado, tipoTransaccion, descripcion);
    }
    
    public Retiro(String id, float monto, Cuenta cuenta, Cliente cliente, Empleado empleado, 
                  String tipoTransaccion, String descripcion) {
        
        // La llamada a 'super' debe coincidir exactamente con el constructor de 7 argumentos de Transaccion.java
        super(
            id,              // String
            monto,           // float
            cuenta,          // Cuenta
            cliente,         // Cliente
            empleado,        // Empleado
            tipoTransaccion, // String
            descripcion      // String
        );
    }

    //Genera ID unico basico
    private static String generarId() {
        int num = (int) (Math.random() * 9000 + 1000); 
        return "TRX-" + num;
    }

    @Override
    public boolean procesar() {

        if (!Validaciones.validarMonto(monto)) {
            throw new IllegalArgumentException("El monto del retiro debe ser mayor a 0.");
        }

        if (cuenta.getSaldo() < monto) {
            System.out.println("Saldo insuficiente para realizar el retiro.");
            return false;
        }

        boolean ok = cuenta.debitar(monto, this);

        if (!ok) {
            System.out.println("No se pudo realizar el retiro.");
            return false;
        }

        System.out.println("Retiro procesado correctamente.");
        System.out.println("Cuenta: " + cuenta.getNumero());
        System.out.println("Monto: S/ " + monto);
        System.out.println("Nuevo saldo: S/ " + cuenta.getSaldo());

        return true;
    }
}
