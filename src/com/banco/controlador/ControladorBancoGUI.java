package com.banco.controlador;

import com.banco.modelo.*;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ControladorBancoGUI {

    private final Banco banco;
    private static final Logger logger = Logger.getLogger(ControladorBancoGUI.class.getName());

    public ControladorBancoGUI(Banco banco) {
        this.banco = banco;
        logger.log(Level.INFO, "Controlador inicializado con instancia de Banco.");
    }

    public Usuario buscarUsuario(String nombre) {
        return banco.buscarUsuario(nombre);
    }
    
    // ... (Métodos 2. Operaciones Bancarias se mantienen igual) ...

    // ===============================================
    // 3. MÉTODOS DE GESTIÓN DE EVENTOS (Menú Cliente/Empleado/Admin)
    //    Cita (NO EXISTE) -> Reemplazada por Atencion
    // ===============================================

    
    public List<Transaccion> obtenerMovimientosCuenta(Cuenta cuenta) {

        if (cuenta == null) {
            return new ArrayList<>();
        }

        // Si la clase Cuenta tiene un método getMovimientos()
        try {
            return cuenta.getMovimientos();
        } catch (Exception e) {
            // Ignorar y probar siguiente
        }

        // Si la lógica de movimientos está centralizada en Banco
        if (banco != null) {
            return banco.obtenerMovimientosPorCuenta(cuenta);
        }

        return new ArrayList<>();
    }
        
    /**
     * El cliente registra un nuevo evento (Atención futura).
     */
    public boolean registrarEventoCliente(UsuarioCliente uc, LocalDate fecha, String motivo) {
        // La lógica en Banco deberá crear un objeto Atencion con estado "Pendiente"
        System.out.println("DEBUG: Registrando evento/solicitud para " + uc.getCliente().getNombre() + " el " + fecha);
        return true; 
    }

    /**
     * El empleado consulta y gestiona eventos pendientes (Atenciones).
     */
    public List<Atencion> obtenerEventosPendientes(UsuarioEmpleado ue) {
        // En tu lógica de Banco, esto devolvería objetos Atencion con estado "Pendiente".
        System.out.println("DEBUG: Obteniendo eventos pendientes del empleado " + ue.getEmpleado().getNombre());
        return List.of(); 
    }

    /**
     * El empleado registra una atención completada.
     */
    public boolean registrarAtencionCompletada(String idCliente, String descripcion) {
        // Lógica para marcar la atención como completada en Banco
        System.out.println("DEBUG: Registrando atención completada para cliente " + idCliente);
        return true; 
    }

    /**
     * El administrador gestiona todos los eventos (Atenciones).
     */
    public List<Atencion> obtenerTodosEventos() {
        // Devuelve una lista de todos los objetos Atencion
        System.out.println("DEBUG: Obteniendo todos los eventos/atenciones del sistema.");
        return List.of(); 
    }
    
    /**
     * Consultar historial de eventos/atenciones (para Empleado).
     */
    public List<Atencion> historialAtenciones() {
        // Llama al Banco para obtener todas las atenciones registradas.
        System.out.println("DEBUG: Consultando historial completo de atenciones.");
        return List.of();
    }
    
    public boolean crearNuevoUsuario(String dni, String nombre, String direccion, String telefono, String email, String tipoPersona) {
        
        if (tipoPersona.equalsIgnoreCase("Cliente")) {
            
            // EL CONTROLADOR DELEGA LA TAREA AL MÉTODO DEL MODELO
            // (La validación y la excepción se manejan en el Modelo)
            return banco.agregarNuevoCliente(dni, nombre, direccion, telefono, email);
            
        }
        
        // Manejo para otros tipos de usuario (Empleado, Admin)
        return false; 
    }
    
    public Cliente buscarCliente(String idCliente) {
        return banco.buscarClientePorId(idCliente);
    }
    
    
    
    public String abrirCuenta(String idCliente, float montoInicial) {
        Cliente cliente = buscarCliente(idCliente);

        if (cliente == null) {
            throw new IllegalArgumentException("Cliente no encontrado o ID inválido.");
        }

        java.util.ArrayList<Cliente> titulares = new java.util.ArrayList<>();
        titulares.add(cliente);

        // Llamada al método existente en el Modelo
        com.banco.modelo.Cuenta nuevaCuenta = banco.crearCuenta(titulares, montoInicial);

        // Asegúrate de que la clase Cliente tiene el método agregarCuenta(Cuenta)
        cliente.agregarCuenta(nuevaCuenta);

        return nuevaCuenta.getNumero(); // Devuelve el número de cuenta para confirmación
    }
    
    public boolean realizarDeposito(Cuenta cuenta, float monto, Cliente clienteQueDeposita) {
        
        // 1. Validación de Pre-condiciones
        if (cuenta == null || clienteQueDeposita == null || monto <= 0) {
            System.err.println("Error: Cuenta, Cliente o Monto no válidos.");
            return false;
        }
        
        // La validación de Validaciones.validarMonto(monto) ya se realiza en la Vista, 
        // pero se mantiene aquí como un doble check de seguridad.
        if (!Validaciones.validarMonto(monto)) {
            System.err.println("Error: El monto no cumple con las reglas de Validaciones.");
            return false;
        }

        try {
            // *** CONSIDERACIÓN DE EMPLEADO ***
            // Como esta ventana se abre desde el menú del cliente, asumimos que no hay un 
            // empleado asociado a la transacción (o el empleado es 'self-service').
            
            Empleado empleadoAsociado = null; 
            
            // 2. Crear el objeto Deposito (Transacción)
            Deposito deposito = new Deposito(monto, cuenta, clienteQueDeposita, empleadoAsociado);
            // 3. Ejecutar la lógica de negocio (Modelo)
            // Esto llama a Deposito.procesar(), que a su vez llama a cuenta.acreditar(monto)
            // y registra la Transaccion.
            // 4. Devolver resultado

            return deposito.procesar();

        } catch (Exception e) {
            // Manejo de excepciones (ej. error de base de datos o lógica de Cuenta)
            System.err.println("Error grave al procesar el depósito en el controlador: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    
    }
    
    public boolean registrarNuevoUsuarioCompleto(String dni, String nombre, String direccion, String telefono, String email, String nombreUsuario, String contrasena, String tipoPersona, String cargo) {
        // 1. Validar datos mínimos
        if (dni.isEmpty() || nombreUsuario.isEmpty() || contrasena.isEmpty()) {
            throw new IllegalArgumentException("DNI, nombre de usuario y contraseña son obligatorios.");
        }

        // 2. Delegar la creación de la persona/usuario al modelo (Banco)
        switch (tipoPersona.toLowerCase()) {
            case "cliente":
                return banco.crearClienteYUsuario(dni, nombre, direccion, telefono, email, nombreUsuario, contrasena);
            case "empleado":
                return banco.crearEmpleadoYUsuario(dni, nombre, direccion, telefono, email, nombreUsuario, contrasena, cargo);
            case "administrador":
                // Asumo que un Admin también tiene datos de persona (DNI, nombre, etc.)
                return banco.crearAdminYUsuario(dni, nombre, direccion, telefono, email, nombreUsuario, contrasena);
            default:
                throw new IllegalArgumentException("Tipo de persona no válido.");
        }
    }
    
    public Usuario buscarUsuarioPorCriterio(String criterio) {
    
        // Asumimos que los DNI son solo números (o cumplen algún patrón específico).
        // Si el criterio es un DNI (ej: solo contiene dígitos y tiene una longitud típica), busca por DNI.
        if (criterio.matches("\\d{8}")) { // Ejemplo: 8 dígitos numéricos

            // El controlador llama al método del Banco (Paso 2.A)
            return banco.obtenerUsuarioAsociadoADNI(criterio);

        } else {

            // Si no se parece a un DNI, asumimos que es un nombre de usuario.
            return banco.buscarUsuario(criterio); 
        }
    }
    
    public boolean modificarUsuarioCompleto(Usuario usuarioActual, 
                                            String nuevoNombre, 
                                            String nuevaDireccion, 
                                            String nuevoTelefono, 
                                            String nuevoEmail, 
                                            String nuevoNombreUsuario, 
                                            String nuevaContrasena, // Puede ser null/vacia si no se cambia
                                            String nuevoCargo) {

        // 1. Delegar a un método que haga la modificación en el Modelo (Banco)
        try {
            return banco.modificarUsuarioYPersona(
                usuarioActual, 
                nuevoNombre, 
                nuevaDireccion, 
                nuevoTelefono, 
                nuevoEmail, 
                nuevoNombreUsuario, 
                nuevaContrasena,
                nuevoCargo
            );
        } catch (IllegalArgumentException e) {
            // Relanzar la excepción para que la Vista la capture y muestre un mensaje de error.
            throw e; 
        }
    }
    
    public boolean eliminarUsuario(String nombreUsuario) {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty()) {
            return false;
        }

        return banco.eliminarUsuario(nombreUsuario);
    }
    
    public List<Atencion> obtenerTodasLasCitas() {
        return this.banco.obtenerListaDeCitas(); 
    }
    
    public boolean marcarCitaComoAtendida(String idCita) {
        return this.banco.actualizarEstadoCita(idCita, true); 
    }
    
    public Atencion buscarCitaPorId(String idCita) {
        return this.banco.buscarCitaPorId(idCita); 
    }
    
    public List<Empleado> obtenerTodosLosEmpleados() {
        // Asume que el modelo (Banco.java) tiene un método para exponer la lista.
        return banco.getListaEmpleados(); 
    }
    
    public Empleado buscarEmpleadoPorNombre(String nombre) {
        List<Empleado> empleados = banco.getListaEmpleados(); 
        
        for (Empleado emp : empleados) {
            // Usamos equalsIgnoreCase para una búsqueda más robusta, aunque 
            // idealmente los nombres son exactos.
            if (emp.getNombre().equalsIgnoreCase(nombre)) {
                return emp;
            }
        }
        return null; 
    }
    
    public boolean registrarNuevaCita(Cliente cliente, String motivo, Empleado empleado, LocalDateTime fechaHora) {
        try {
            // Delegamos la lógica de creación y validación al modelo.
            // Necesitas agregar este método en Banco.java
            banco.registrarCita(cliente, motivo, empleado, fechaHora);
            return true;
        } catch (IllegalArgumentException e) {
            // Este catch permite que la GUI capture errores de validación (motivo corto, etc.)
            // y los muestre al usuario.
            throw e; // Relanza la excepción para que la GUI la maneje
        } catch (Exception e) {
            System.err.println("Error interno al registrar cita: " + e.getMessage());
            return false;
        }
    }
    
    public double getParametroDouble(String nombre) {
        try {
            // 1. Obtener el valor como String del Modelo
            String valorString = banco.getParametro(nombre);
            // 2. Convertir a double y retornar
            return Double.parseDouble(valorString);
        } catch (IllegalArgumentException e) {
            // Re-lanzar o manejar un error si el parámetro no existe en el Banco
            logger.log(Level.SEVERE, "Error al obtener o convertir parámetro double: " + nombre, e);
            throw new RuntimeException("Error fatal: Parámetro de tipo double no disponible o mal configurado.", e);
        }
    }
    
    public int getParametroInt(String nombre) {
        String valorString;
        try {
            // 1. Obtener el valor como String del Modelo (puede lanzar IllegalArgumentException si no existe)
            valorString = banco.getParametro(nombre);
        } catch (IllegalArgumentException e) {
            // Este error significa que el parámetro no existe en la configuración del Banco.
            logger.log(Level.SEVERE, "Error de configuración: Parámetro INT no definido: " + nombre, e);
            throw new RuntimeException("Fallo del sistema: Parámetro INT '" + nombre + "' no existe en el Banco.", e);
        }
        
        try {
            // 2. Convertir a int y retornar (puede lanzar NumberFormatException si el valor es texto)
            return Integer.parseInt(valorString);
        } catch (NumberFormatException e) {
            // Este error significa que el valor guardado en el Banco no es un número entero.
            logger.log(Level.SEVERE, "Error de formato: Valor de parámetro INT incorrecto para: " + nombre, e);
            throw new RuntimeException("Fallo del sistema: Valor de parámetro INT '" + nombre + "' tiene formato incorrecto.", e);
        }
    }
    
    public boolean actualizarParametro(String nombre, String valor) {
        try {
            // Delegar al Banco la tarea de establecer el parámetro
            banco.setParametro(nombre, valor);
            return true;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Fallo al actualizar parámetro: " + nombre, e);
            return false;
        }
    }
    
    public List<Atencion> obtenerCitasPorEmpleado(String idEmpleado) {
       
        List<Atencion> citasFiltradas = new ArrayList<>();
        return new java.util.ArrayList<>(); 
    }
    
    public boolean registrarAtencion(String dniCliente, String tipoAtencion, String notas) {
    
        if (dniCliente == null || dniCliente.isEmpty()) {
            System.err.println("Error: DNI del cliente es nulo o vacío.");
            return false;
        }

        try {
            
            System.out.println("✅ REGISTRO DE ATENCIÓN EXITOSO");
            System.out.println("   - Cliente DNI: " + dniCliente);
            System.out.println("   - Tipo: " + tipoAtencion);
            System.out.println("   - Notas: " + notas);

            // Simulación de éxito
            return true; 

        } catch (Exception e) {
            System.err.println("Error al intentar guardar el registro de atención: " + e.getMessage());
            // En un sistema real, se registraría el error a través del logger
            return false;
        }
    }
    
    public java.util.List<com.banco.modelo.Atencion> obtenerCitasCliente(com.banco.modelo.Cliente cliente) {
        return banco.obtenerCitasCliente(cliente); 
    }
    
    public boolean cancelarAtencion(String idAtencion) {
        // Delega al modelo para que actualice el estado en la lista maestra.
        return banco.cancelarAtencion(idAtencion); 
    }
    
    public String getNotasAtencion(String idAtencion) {
        // Delega la búsqueda al modelo
        return banco.obtenerNotasAtencion(idAtencion);
    }
    
    
    
    
   
}
