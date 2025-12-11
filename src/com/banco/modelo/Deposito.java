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

public class Deposito extends Transaccion {

    public Deposito(String id, float monto, LocalDateTime fechaHora,
                    Cuenta cuenta, Cliente cliente, Empleado empleado,
                    String tipoTransaccion, String descripcion) {

        super(id, monto, fechaHora, cuenta, cliente, empleado, tipoTransaccion, descripcion);
    }
    
    public Deposito(float monto, Cuenta cuenta, Cliente cliente, Empleado empleado) {
        this(
            generarId(),
            monto,
            LocalDateTime.now(),
            cuenta,
            cliente,
            empleado,
            "DEPOSITO",
            "Depósito en efectivo o transferencia"
        );
    }

    //Genera ID unico basico
    private static String generarId() {
        int num = (int) (Math.random() * 9000 + 1000);  // 1000–9999
        return "TRX-" + num;
    }

    public boolean procesar() {
        float montoTransaccion = this.getMonto(); 
        Cuenta cuentaTransaccion = this.getCuenta();

        // 1. Validación 
        if (!Validaciones.validarMonto(montoTransaccion)) {
            System.err.println("Error de validación: El monto del depósito debe ser mayor a 0.");
            return false;
        }

        // 2. Ejecutar la lógica de negocio en la Cuenta
        // Se llama al método corregido en Cuenta.java (que acepta el monto y el objeto Deposito/this)
        boolean exito = cuentaTransaccion.acreditar(montoTransaccion, this);

        if (exito) {
            // 3. Imprimir el resultado para consola/logs
            System.out.println("----------------------------------------");
            System.out.println("✅ Depósito procesado correctamente.");
            System.out.println("Cuenta: " + cuentaTransaccion.getNumero());
            System.out.println("Monto depositado: S/ " + montoTransaccion);
            System.out.println("Nuevo saldo: S/ " + cuentaTransaccion.getSaldo());
            System.out.println("----------------------------------------");
        } else {
            System.err.println("❌ ERROR: La acreditación falló en la cuenta. (Posible error interno)");
        }
        
        // 4. Devolver el resultado de la operación
        return exito;
    }
}
