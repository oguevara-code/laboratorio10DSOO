package com.banco.modelo;

import com.banco.dao.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Banco {

    public List<Cliente> clientes = new ArrayList<>();
    public List<Empleado> empleados = new ArrayList<>();
    public List<Usuario> usuarios = new ArrayList<>();
    public List<Cuenta> cuentas = new ArrayList<>();
    // DAOs para acceso a base de datos
    private ClienteDAO clienteDAO;
    private EmpleadoDAO empleadoDAO;
    private CuentaDAO cuentaDAO;
    private UsuarioDAO usuarioDAO;
    private AtencionDAO atencionDAO;
    private TransaccionDAO transaccionDAO;
    
    private final Map<String, String> parametrosSistema;
    private static final Logger logger = Logger.getLogger(Banco.class.getName());
    
    private Scanner sc = new Scanner(System.in);
    
    // Constructor que recibe la conexión y crea todos los DAOs
    public Banco(Connection conexion) {
        this.clienteDAO = new ClienteDAO(conexion);
        this.empleadoDAO = new EmpleadoDAO(conexion);
        this.cuentaDAO = new CuentaDAO(conexion);
        this.usuarioDAO = new UsuarioDAO(conexion);
        this.atencionDAO = new AtencionDAO(conexion);
        this.transaccionDAO = new TransaccionDAO(conexion);
        
        this.parametrosSistema = new HashMap<>();
        cargarParametrosPorDefecto();
    }
    
    // ====== TRANSACCIONES ======
    
    public List<Transaccion> obtenerMovimientosPorCuenta(Cuenta cuenta) {
        try {
            return transaccionDAO.obtenerTransaccionesPorCuenta(cuenta.getNumero());
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al obtener movimientos", e);
            return new ArrayList<>();
        }
    }

    // ====== AUXILIARES ======
    public int leerInt() {
        while (true) {
            if (sc.hasNextInt()) {
                int n = sc.nextInt();
                sc.nextLine();
                if (n >= 0) return n;
            } else {
                sc.next();
            }
            System.out.print("Número inválido. Intente nuevamente: ");
        }
    }

    public float leerFloat() {
        while (true) {
            if (sc.hasNextFloat()) {
                float f = sc.nextFloat();
                sc.nextLine();
                if (f >= 0) return f;
            } else {
                sc.next();
            }
            System.out.print("Monto inválido. Intente nuevamente: ");
        }
    }

    public String leerTextoNoVacio(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
        } while (Validaciones.esTextoVacio(texto));
        return texto;
    }

    // ====== USUARIOS ======
    
    public void agregarUsuario(Usuario u) {
        try {
            usuarioDAO.agregarUsuario(u);
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al agregar usuario", e);
            throw new RuntimeException("Error al agregar usuario: " + e.getMessage());
        }
    }

    public Usuario buscarUsuario(String nombreUsuario) {
        if (Validaciones.esTextoVacio(nombreUsuario)) return null;
        
        try {
            return usuarioDAO.buscarUsuario(nombreUsuario.trim());
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al buscar usuario", e);
            return null;
        }
    }

    public Usuario login() {
        Usuario usuarioLogueado = null;
        while (usuarioLogueado == null) {
            String nombre = leerTextoNoVacio("Usuario: ");
            String pass = leerTextoNoVacio("Contraseña: ");

            Usuario u = buscarUsuario(nombre);

            if (u != null && u.login(nombre, pass)) {
                usuarioLogueado = u;
            } else {
                System.out.println("Usuario o contraseña incorrectos.\n");
            }
        }

        System.out.println("\n¡Bienvenido " + usuarioLogueado.getNombreUsuario() + "!");
        usuarioLogueado.mostrarPermisos();
        return usuarioLogueado;
    }

    // ====== CLIENTES ======
    
    public void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");
        try {
            List<Cliente> clientes = clienteDAO.obtenerTodosClientes();
            for (Cliente c : clientes) {
                System.out.println(c.getIdCliente() + " - " + c.getNombre());
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al listar clientes", e);
            System.out.println("Error al obtener la lista de clientes.");
        }
    }

    public Cliente seleccionarCliente() {
        listarClientes();
        String id = leerTextoNoVacio("ID Cliente: ");

        try {
            Cliente cliente = clienteDAO.buscarClientePorId(id);
            if (cliente == null) {
                System.out.println("✖ No existe ese cliente.");
            }
            return cliente;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al seleccionar cliente", e);
            System.out.println("✖ Error al buscar el cliente.");
            return null;
        }
    }

    public Cliente buscarClientePorDNI(String dni) {
        if (Validaciones.esTextoVacio(dni)) return null;

        try {
            return clienteDAO.buscarClientePorDNI(dni.trim());
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al buscar cliente por DNI", e);
            return null;
        }
    }
    
    public Cliente buscarClientePorId(String idCliente) {
        if (idCliente == null) return null;

        try {
            return clienteDAO.buscarClientePorId(idCliente);
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al buscar cliente por ID", e);
            return null;
        }
    }
    
    public boolean agregarNuevoCliente(String dni, String nombre, String direccion, String telefono, String email) {
        // Validar DNI único
        if (buscarClientePorDNI(dni) != null) {
            throw new IllegalArgumentException("El DNI ya se encuentra registrado.");
        }

        Cliente nuevoCliente = new Cliente(dni, nombre, direccion, telefono, email);

        try {
            return clienteDAO.agregarCliente(nuevoCliente);
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al agregar cliente", e);
            throw new RuntimeException("Error al agregar cliente: " + e.getMessage());
        }
    }

    // ====== EMPLEADOS ======
    
    public void listarEmpleados() {
        System.out.println("\n--- LISTA DE EMPLEADOS ---");
        try {
            List<Empleado> empleados = empleadoDAO.obtenerTodosEmpleados();
            for (Empleado e : empleados) {
                System.out.println(e.getIdEmpleado() + " - " + e.getNombre());
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al listar empleados", e);
            System.out.println("Error al obtener la lista de empleados.");
        }
    }

    public Empleado seleccionarEmpleado() {
        listarEmpleados();
        String id = leerTextoNoVacio("ID Empleado: ");

        try {
            Empleado empleado = empleadoDAO.buscarEmpleadoPorId(id);
            if (empleado == null) {
                System.out.println("✖ No existe ese empleado.");
            }
            return empleado;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al seleccionar empleado", e);
            System.out.println("✖ Error al buscar el empleado.");
            return null;
        }
    }
    
    public Empleado buscarEmpleadoPorDNI(String dni) {
        if (Validaciones.esTextoVacio(dni)) return null;

        try {
            return empleadoDAO.buscarEmpleadoPorDNI(dni.trim());
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al buscar empleado por DNI", e);
            return null;
        }
    }
    
    public List<Empleado> getListaEmpleados() {
        try {
            return empleadoDAO.obtenerTodosEmpleados();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al obtener lista de empleados", e);
            return new ArrayList<>();
        }
    }

    // ====== CUENTAS ======
    
    public Cuenta crearCuenta(ArrayList<Cliente> titulares, float saldoInicial) {
        if (titulares == null || titulares.isEmpty()) {
            throw new IllegalArgumentException("La cuenta debe tener al menos un titular.");
        }

        if (!Validaciones.validarMonto(saldoInicial)) {
            throw new IllegalArgumentException("Monto inicial inválido.");
        }

        try {
            // Generar número de cuenta único
            int totalCuentas = cuentaDAO.obtenerTodasCuentas().size();
            String numero = "C-" + (totalCuentas + 1);

            Cuenta cuenta = new Cuenta(numero, "Ahorros", saldoInicial, titulares);
            
            if (cuentaDAO.agregarCuenta(cuenta)) {
                // Asociar titulares con la cuenta
                for (Cliente titular : titulares) {
                    cuentaDAO.agregarTitularCuenta(numero, titular.getIdCliente());
                }
                return cuenta;
            }
            return null;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al crear cuenta", e);
            throw new RuntimeException("Error al crear cuenta: " + e.getMessage());
        }
    }
    
    public void crearCuentaCliente(UsuarioCliente uc) {
        Cliente cliente = uc.getCliente();
        if (cliente == null) return;

        System.out.print("Saldo inicial: ");
        float saldo = leerFloat();

        ArrayList<Cliente> titulares = new ArrayList<>();
        titulares.add(cliente);

        try {
            Cuenta cuenta = crearCuenta(titulares, saldo);
            if (cuenta != null) {
                System.out.println("✅ Cuenta creada con número: " + cuenta.getNumero());
            } else {
                System.out.println("✖ Error al crear la cuenta.");
            }
        } catch (Exception e) {
            System.out.println("✖ " + e.getMessage());
        }
    }

    // ====== CITAS / ATENCIONES ======
    
    public void registrarCita(Cliente cliente, String motivo, Empleado empleado, java.time.LocalDateTime fechaHora) {
        try {
            Atencion nuevaCita = new Atencion(cliente, motivo, empleado, fechaHora);
            
            if (atencionDAO.agregarAtencion(nuevaCita)) {
                logger.log(Level.INFO, "Cita registrada exitosamente");
            } else {
                throw new RuntimeException("Error al registrar la cita en la base de datos");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al registrar cita", e);
            throw new RuntimeException("Error al registrar cita: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Error de datos en la cita: " + e.getMessage());
        }
    }

    public void consultarCitas(UsuarioCliente uc) {
        Cliente cliente = uc.getCliente();
        System.out.println("\n--- MIS CITAS ---");
        
        try {
            List<Atencion> citasCliente = atencionDAO.obtenerCitasPorCliente(cliente.getIdCliente());
            
            if (citasCliente.isEmpty()) {
                System.out.println("No tienes citas registradas.");
                return;
            }
            
            for (Atencion a : citasCliente) {
                System.out.println("ID: " + a.getId() +
                        " | Motivo: " + a.getMotivo() +
                        " | Empleado: " + a.getEmpleado().getNombre() +
                        " | Fecha: " + a.getFechaHora() +
                        " | Estado: " + a.getEstado());
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al consultar citas", e);
            System.out.println("Error al obtener las citas.");
        }
    }
    
    public List<Atencion> obtenerCitasCliente(Cliente cliente) {
        try {
            return atencionDAO.obtenerCitasPorCliente(cliente.getIdCliente());
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al obtener citas del cliente", e);
            return new ArrayList<>();
        }
    }
    
    public List<Atencion> obtenerListaDeCitas() {
        try {
            return atencionDAO.obtenerTodasAtenciones();
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al obtener lista de citas", e);
            return new ArrayList<>();
        }
    }
    
    public Atencion buscarCitaPorId(String idCita) {
        try {
            return atencionDAO.buscarAtencionPorId(idCita);
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al buscar cita", e);
            return null;
        }
    }
    
    public boolean actualizarEstadoCita(String idCita, boolean estado) {
        try {
            Atencion cita = buscarCitaPorId(idCita);
            if (cita != null && cita.isAtendido() != estado) {
                cita.setAtendido(estado);
                return atencionDAO.actualizarAtencion(cita);
            }
            return false;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al actualizar estado de cita", e);
            return false;
        }
    }
    
    public boolean cancelarAtencion(String idAtencion) {
        try {
            Atencion atencion = atencionDAO.buscarAtencionPorId(idAtencion);
            
            if (atencion == null) return false;
            
            if (atencion.getEstado().equalsIgnoreCase("Agendada") || 
                atencion.getEstado().equalsIgnoreCase("Pendiente")) {
                atencion.setEstado("Cancelada");
                return atencionDAO.actualizarAtencion(atencion);
            }
            return false;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al cancelar atención", e);
            return false;
        }
    }
    
    public String obtenerNotasAtencion(String idAtencion) {
        try {
            Atencion atencion = atencionDAO.buscarAtencionPorId(idAtencion);
            if (atencion != null) {
                return atencion.getNotas();
            }
            return "No se encontró la atención.";
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al obtener notas", e);
            return "Detalles no disponibles para esta cita.";
        }
    }

    // ====== EMPLEADO ======
    
    public void gestionarCitas(UsuarioEmpleado ue) {
        try {
            List<Atencion> citas = atencionDAO.obtenerTodasAtenciones();
            
            if (citas.isEmpty()) {
                System.out.println("No hay citas registradas.");
                return;
            }

            for (Atencion a : citas) {
                System.out.println("ID: " + a.getId() + 
                        " | Cliente: " + a.getCliente().getNombre() +
                        " | Motivo: " + a.getMotivo() +
                        " | Empleado: " + a.getEmpleado().getNombre() +
                        " | Fecha: " + a.getFechaHora() +
                        " | Estado: " + (a.isAtendido() ? "Atendido" : "Pendiente"));
            }

            String id = leerTextoNoVacio("\nIngrese ID de la cita para marcar como atendida (0 para salir): ");

            if (id.equals("0")) return;

            Atencion cita = buscarCitaPorId(id);

            if (cita == null) {
                System.out.println("✖ Cita no encontrada.");
                return;
            }

            cita.setAtendido(true);
            if (atencionDAO.actualizarAtencion(cita)) {
                System.out.println("✅ Cita ID " + cita.getId() + " marcada como atendida.");
            } else {
                System.out.println("✖ Error al actualizar la cita.");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al gestionar citas", e);
            System.out.println("Error al gestionar las citas.");
        }
    }

    public void registrarAtencion(UsuarioEmpleado ue) {
        Cliente cliente = seleccionarCliente();
        if (cliente == null) return;

        Empleado empleado = ue.getEmpleado();
        if (empleado == null) empleado = seleccionarEmpleado();

        System.out.print("Motivo de atención: ");
        String motivo = sc.nextLine();

        try {
            Atencion atencion = new Atencion(cliente, motivo, empleado);
            if (atencionDAO.agregarAtencion(atencion)) {
                System.out.println("✅ Atención registrada con ID: " + atencion.getId());
            } else {
                System.out.println("✖ Error al registrar la atención.");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al registrar atención", e);
            System.out.println("✖ Error al registrar la atención.");
        }
    }

    public void historialCitas() {
        System.out.println("\n--- HISTORIAL DE CITAS ---");

        try {
            List<Atencion> citas = atencionDAO.obtenerTodasAtenciones();
            
            if (citas.isEmpty()) {
                System.out.println("No hay citas registradas.");
                return;
            }

            // Ordenar por fecha más reciente
            citas.sort((a, b) -> b.getFechaHora().compareTo(a.getFechaHora()));

            for (Atencion a : citas) {
                System.out.println(
                        "ID: " + a.getId() +
                        " | Cliente: " + a.getCliente().getNombre() +
                        " | Empleado: " + a.getEmpleado().getNombre() +
                        " | Motivo: " + a.getMotivo() +
                        " | Estado: " + (a.isAtendido() ? "Atendido" : "Pendiente") +
                        " | Fecha: " + a.getFechaHora()
                );
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al obtener historial de citas", e);
            System.out.println("Error al obtener el historial.");
        }
    }

    // ====== ADMINISTRADOR ======
    
    public void crearUsuario() {
        System.out.println("\n--- CREAR USUARIO ---");

        String nombre = leerTextoNoVacio("Nombre de usuario: ");

        if (buscarUsuario(nombre) != null) {
            System.out.println("✖ El nombre de usuario ya está en uso.");
            return;
        }

        String pass = leerTextoNoVacio("Contraseña: ");

        System.out.println("Tipo de usuario (1=Cliente, 2=Empleado, 3=Admin): ");
        int tipo = leerInt();

        Usuario u = null;

        switch (tipo) {
            case 1 -> {
                Cliente c = seleccionarCliente();
                if (c != null) u = new UsuarioCliente(nombre, pass, c);
            }
            case 2 -> {
                Empleado e = seleccionarEmpleado();
                if (e != null) u = new UsuarioEmpleado(nombre, pass, e);
            }
            case 3 -> {
                Empleado e = seleccionarEmpleado();
                if (e != null) u = new UsuarioAdministrador(nombre, pass, e);
            }
            default -> {
                System.out.println("✖ Tipo inválido.");
                return;
            }
        }

        if (u != null) {
            agregarUsuario(u);
            System.out.println("✅ Usuario creado correctamente.");
        }
    }

    public void modificarUsuario() {
        System.out.println("\n--- MODIFICAR USUARIO ---");

        String nombre = leerTextoNoVacio("Nombre de usuario a modificar: ");
        Usuario u = buscarUsuario(nombre);

        if (u == null) {
            System.out.println("✖ Usuario no encontrado.");
            return;
        }

        String pass = leerTextoNoVacio("Nueva contraseña: ");

        try {
            u.setContrasena(pass);
            if (usuarioDAO.actualizarUsuario(u)) {
                System.out.println("✅ Usuario modificado correctamente.");
            } else {
                System.out.println("✖ Error al modificar el usuario.");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al modificar usuario", e);
            System.out.println("✖ Error al modificar el usuario.");
        } catch (IllegalArgumentException e) {
            System.out.println("✖ " + e.getMessage());
        }
    }

    public void eliminarUsuario() {
        System.out.println("\n--- ELIMINAR USUARIO ---");

        String nombre = leerTextoNoVacio("Nombre de usuario a eliminar: ");
        Usuario u = buscarUsuario(nombre);

        if (u == null) {
            System.out.println("✖ Usuario no encontrado.");
            return;
        }

        try {
            if (usuarioDAO.eliminarUsuario(nombre)) {
                System.out.println("✅ Usuario eliminado correctamente.");
            } else {
                System.out.println("✖ Error al eliminar el usuario.");
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al eliminar usuario", e);
            System.out.println("✖ Error al eliminar el usuario.");
        }
    }
    
    public boolean eliminarUsuario(String nombreUsuario) {
        try {
            Usuario usuarioAEliminar = buscarUsuario(nombreUsuario);

            if (usuarioAEliminar == null) return false;

            // Eliminar la persona asociada
            boolean eliminadoPersona = false;
            if (usuarioAEliminar instanceof UsuarioCliente) {
                Cliente cliente = ((UsuarioCliente) usuarioAEliminar).getCliente();
                if (cliente != null) {
                    eliminadoPersona = clienteDAO.eliminarCliente(cliente.getIdCliente());
                }
            } else if (usuarioAEliminar instanceof UsuarioEmpleado) {
                Empleado empleado = ((UsuarioEmpleado) usuarioAEliminar).getEmpleado();
                if (empleado != null) {
                    eliminadoPersona = empleadoDAO.eliminarEmpleado(empleado.getIdEmpleado());
                }
            }

            // Eliminar el usuario
            boolean eliminadoUsuario = usuarioDAO.eliminarUsuario(nombreUsuario);

            return eliminadoUsuario && eliminadoPersona;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al eliminar usuario y persona", e);
            return false;
        }
    }

    public void gestionarTodasCitas() {
        System.out.println("\n--- GESTIONAR TODAS LAS CITAS ---");

        try {
            List<Atencion> citas = atencionDAO.obtenerTodasAtenciones();
            
            if (citas.isEmpty()) {
                System.out.println("No hay citas registradas.");
                return;
            }

            for (Atencion a : citas) {
                System.out.println(
                        "ID: " + a.getId() +
                        " | Cliente: " + a.getCliente().getNombre() +
                        " | Empleado: " + a.getEmpleado().getNombre() +
                        " | Motivo: " + a.getMotivo() +
                        " | Fecha: " + a.getFechaHora()
                );
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al gestionar citas", e);
            System.out.println("Error al obtener las citas.");
        }
    }

    public void accesoCompleto() {
        System.out.println("\n--- ACCESO COMPLETO ---");

        listarClientes();
        listarEmpleados();

        try {
            List<Cliente> clientes = clienteDAO.obtenerTodosClientes();
            for (Cliente c : clientes) {
                System.out.println("\nCuentas de " + c.getNombre());
                List<Cuenta> cuentasCliente = cuentaDAO.obtenerCuentasPorCliente(c.getIdCliente());
                for (Cuenta cu : cuentasCliente) {
                    System.out.println(" - " + cu.getNumero() + " Saldo: " + cu.getSaldo());
                }
            }
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al obtener acceso completo", e);
            System.out.println("Error al obtener información completa.");
        }

        historialCitas();
    }
    
    // ====== GESTIÓN DE USUARIOS Y PERSONAS ======
    
    public Usuario obtenerUsuarioAsociadoADNI(String dniPersona) {
        Cliente cliente = buscarClientePorDNI(dniPersona);
        if (cliente != null) {
            try {
                return usuarioDAO.buscarUsuarioPorPersona(cliente.getIdCliente(), "CLIENTE");
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error al buscar usuario por DNI", e);
            }
        }

        Empleado empleado = buscarEmpleadoPorDNI(dniPersona);
        if (empleado != null) {
            try {
                Usuario u = usuarioDAO.buscarUsuarioPorPersona(empleado.getIdEmpleado(), "EMPLEADO");
                if (u == null) {
                    u = usuarioDAO.buscarUsuarioPorPersona(empleado.getIdEmpleado(), "ADMIN");
                }
                return u;
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error al buscar usuario por DNI", e);
            }
        }
        return null;
    }
    
    public boolean crearClienteYUsuario(String dni, String nombre, String direccion, String telefono, String email, String nombreUsuario, String contrasena) {
        // Validación de unicidad
        if (buscarUsuario(nombreUsuario) != null) {
            throw new IllegalArgumentException("El nombre de usuario ya está registrado.");
        }
        if (buscarClientePorId(dni) != null) {
            throw new IllegalArgumentException("El DNI/ID del cliente ya está registrado.");
        }

        try {
            // Crear Cliente
            Cliente nuevoCliente = new Cliente(dni, nombre, direccion, telefono, email);
            if (!clienteDAO.agregarCliente(nuevoCliente)) {
                return false;
            }

            // Crear Usuario
            UsuarioCliente nuevoUsuarioCliente = new UsuarioCliente(nombreUsuario, contrasena, nuevoCliente);
            if (!usuarioDAO.agregarUsuario(nuevoUsuarioCliente)) {
                // Rollback: eliminar el cliente si falla la creación del usuario
                clienteDAO.eliminarCliente(dni);
                return false;
            }

            System.out.println("✅ Cliente y UsuarioCliente creados para: " + nombre);
            return true;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al crear Cliente y UsuarioCliente", e);
            System.err.println("Error al crear Cliente y UsuarioCliente: " + e.getMessage());
            return false;
        }
    }
    
    public boolean crearEmpleadoYUsuario(String dni, String nombre, String direccion, String telefono, String email, String nombreUsuario, String contrasena, String cargo) {
        // Validación de unicidad
        if (buscarUsuario(nombreUsuario) != null) {
            throw new IllegalArgumentException("El nombre de usuario ya está registrado.");
        }

        try {
            // Crear Empleado
            Empleado nuevoEmpleado = new Empleado(dni, nombre, direccion, telefono, email, cargo);
            if (!empleadoDAO.agregarEmpleado(nuevoEmpleado)) {
                return false;
            }

            // Crear Usuario
            UsuarioEmpleado nuevoUsuarioEmpleado = new UsuarioEmpleado(nombreUsuario, contrasena, nuevoEmpleado);
            if (!usuarioDAO.agregarUsuario(nuevoUsuarioEmpleado)) {
                empleadoDAO.eliminarEmpleado(dni);
                return false;
            }

            System.out.println("✅ Empleado y UsuarioEmpleado (" + cargo + ") creados para: " + nombre);
            return true;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al crear Empleado y UsuarioEmpleado", e);
            System.err.println("Error al crear Empleado y UsuarioEmpleado: " + e.getMessage());
            return false;
        }
    }
    
    public boolean crearAdminYUsuario(String dni, String nombre, String direccion, String telefono, String email, String nombreUsuario, String contrasena) {
        final String CARGO_ADMIN = "Administrador Principal";

        if (buscarUsuario(nombreUsuario) != null) {
            throw new IllegalArgumentException("El nombre de usuario ya está registrado.");
        }

        try {
            Empleado nuevoAdmin = new Empleado(dni, nombre, direccion, telefono, email, CARGO_ADMIN);
            if (!empleadoDAO.agregarEmpleado(nuevoAdmin)) {
                return false;
            }

            UsuarioAdministrador nuevoUsuarioAdmin = new UsuarioAdministrador(nombreUsuario, contrasena, nuevoAdmin);
            if (!usuarioDAO.agregarUsuario(nuevoUsuarioAdmin)) {
                empleadoDAO.eliminarEmpleado(dni);
                return false;
            }

            System.out.println("✅ Administrador y UsuarioAdministrador creados para: " + nombre);
            return true;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al crear Administrador y UsuarioAdministrador", e);
            System.err.println("Error al crear Administrador y UsuarioAdministrador: " + e.getMessage());
            return false;
        }
    }
    
    public boolean modificarDatosPersona(String dniPersona, String nuevoNombre, String nuevaDireccion, String nuevoTelefono, String nuevoEmail, String nuevoCargo) {
        try {
            Cliente cliente = buscarClientePorDNI(dniPersona);
            if (cliente != null) {
                cliente.setNombre(nuevoNombre);
                cliente.setDireccion(nuevaDireccion);
                cliente.setTelefono(nuevoTelefono);
                cliente.setEmail(nuevoEmail);
                return clienteDAO.actualizarCliente(cliente);
            }

            Empleado empleado = buscarEmpleadoPorDNI(dniPersona);
            if (empleado != null) {
                empleado.setNombre(nuevoNombre);
                empleado.setDireccion(nuevaDireccion);
                empleado.setTelefono(nuevoTelefono);
                empleado.setEmail(nuevoEmail);

                if (nuevoCargo != null && !nuevoCargo.trim().isEmpty()) {
                    empleado.setCargo(nuevoCargo);
                }
                return empleadoDAO.actualizarEmpleado(empleado);
            }

            return false;
        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al modificar datos de persona", e);
            return false;
        }
    }
    
    public boolean modificarUsuarioLogin(String dniPersona, String nombreUsuarioAnterior, String nuevoNombreUsuario, String nuevaContrasena) {
        try {
            Usuario u = buscarUsuario(nombreUsuarioAnterior);
            if (u == null) return false;

            if (!nuevoNombreUsuario.equals(u.getNombreUsuario())) {
                if (buscarUsuario(nuevoNombreUsuario) != null) {
                    throw new IllegalArgumentException("El nuevo nombre de usuario ya está en uso.");
                }
                u.setNombreUsuario(nuevoNombreUsuario);
            }

            u.setContrasena(nuevaContrasena);
            return usuarioDAO.actualizarUsuario(u);

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al modificar usuario login", e);
            return false;
        }
    }
    
    public boolean eliminarUsuarioYPersona(String dniPersona, String nombreUsuario) {
        try {
            Usuario usuarioAEliminar = buscarUsuario(nombreUsuario);
            if (usuarioAEliminar == null) return false;

            boolean eliminadoPersona = false;
            if (usuarioAEliminar instanceof UsuarioCliente) {
                Cliente cliente = ((UsuarioCliente) usuarioAEliminar).getCliente();
                if (cliente != null) {
                    eliminadoPersona = clienteDAO.eliminarCliente(cliente.getIdCliente());
                }
            } else if (usuarioAEliminar instanceof UsuarioEmpleado) {
                Empleado empleado = ((UsuarioEmpleado) usuarioAEliminar).getEmpleado();
                if (empleado != null) {
                    eliminadoPersona = empleadoDAO.eliminarEmpleado(empleado.getIdEmpleado());
                }
            }

            boolean eliminadoUsuario = usuarioDAO.eliminarUsuario(nombreUsuario);
            return eliminadoUsuario && eliminadoPersona;

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al eliminar usuario y persona", e);
            return false;
        }
    }
    
    public boolean modificarUsuarioYPersona(Usuario usuarioActual, String nuevoNombre, String nuevaDireccion, String nuevoTelefono, String nuevoEmail, String nuevoNombreUsuario, String nuevaContrasena, String nuevoCargo) {
        if (usuarioActual == null) {
            throw new IllegalArgumentException("El usuario a modificar no puede ser nulo.");
        }

        try {
            Persona persona = usuarioActual.getPersonaAsociada();
            persona.setNombre(nuevoNombre);
            persona.setDireccion(nuevaDireccion);
            persona.setTelefono(nuevoTelefono);
            persona.setEmail(nuevoEmail);

            // Actualizar en base de datos según el tipo
            if (persona instanceof Cliente) {
                clienteDAO.actualizarCliente((Cliente) persona);
            } else if (persona instanceof Empleado) {
                if (nuevoCargo != null && !nuevoCargo.trim().isEmpty()) {
                    ((Empleado) persona).setCargo(nuevoCargo);
                }
                empleadoDAO.actualizarEmpleado((Empleado) persona);
            }

            // Actualizar usuario
            if (nuevoNombreUsuario != null && !nuevoNombreUsuario.equals(usuarioActual.getNombreUsuario())) {
                if (buscarUsuario(nuevoNombreUsuario) != null) {
                    throw new IllegalArgumentException("El nuevo nombre de usuario ya está en uso.");
                }
                usuarioActual.setNombreUsuario(nuevoNombreUsuario);
            }

            if (nuevaContrasena != null && !nuevaContrasena.trim().isEmpty()) {
                usuarioActual.setContrasena(nuevaContrasena);
            }

            return usuarioDAO.actualizarUsuario(usuarioActual);

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error al modificar usuario y persona", e);
            return false;
        }
    }
    
    // ====== PARÁMETROS DEL SISTEMA ======
    
    private void cargarParametrosPorDefecto() {
        logger.log(Level.INFO, "Inicializando parámetros del sistema...");
        // Parámetros en memoria (sin base de datos)
        parametrosSistema.put("TASA_INTERES", "0.05");          // 5% de interés
        parametrosSistema.put("SALDO_MINIMO_APERTURA", "100.00"); // Saldo mínimo para cuentas
        parametrosSistema.put("LIMITE_PRESTAMO", "50000.00");    // Límite máx. de préstamo
        parametrosSistema.put("MAX_DIAS_CITA", "30");           // Días máx. para agendar citas
    }
    
    public String getParametro(String nombre) {
        String valor = parametrosSistema.get(nombre);
        if (valor == null) {
            logger.log(Level.WARNING, "Parámetro no encontrado: " + nombre);
            throw new IllegalArgumentException("Parámetro no configurado: " + nombre);
        }
        return valor;
    }
    
    public void setParametro(String nombre, String valor) {
        if (!parametrosSistema.containsKey(nombre)) {
            logger.log(Level.WARNING, "Intentando establecer parámetro no existente: " + nombre);
            throw new IllegalArgumentException("El parámetro " + nombre + " no existe y no puede ser creado.");
        }
        
        parametrosSistema.put(nombre, valor);
        logger.log(Level.INFO, "Parámetro modificado: {0} = {1}", new Object[]{nombre, valor});
        
        // NOTA: Si en el futuro quieres persistir parámetros en BD, 
        // aquí crearías la tabla 'parametros_sistema' y usarías ParametroDAO
    }
    
    public void cargarClientes() {
        try {
            this.clientes = clienteDAO.listarClientes();
        } catch (Exception e) {
            this.clientes = new ArrayList<>();
            e.printStackTrace();
        }
    }

    public void cargarEmpleados() {
        try {
            this.empleados = empleadoDAO.listarEmpleados();
        } catch (Exception e) {
            this.empleados = new ArrayList<>();
            e.printStackTrace();
        }
    }

    public void cargarUsuarios() {
        try {
            this.usuarios = usuarioDAO.listarUsuarios();
        } catch (Exception e) {
            this.usuarios = new ArrayList<>();
            e.printStackTrace();
        }
    }

    public void cargarCuentas() {
        try {
            this.cuentas = cuentaDAO.obtenerTodasCuentas();
        } catch (Exception e) {
            this.cuentas = new ArrayList<>();
            e.printStackTrace();
        }
    }
   
    
    public ClienteDAO getClienteDAO() {
        return clienteDAO;
    }

    public EmpleadoDAO getEmpleadoDAO() {
        return empleadoDAO;
    }

    public CuentaDAO getCuentaDAO() {
        return cuentaDAO;
    }

    public UsuarioDAO getUsuarioDAO() {
        return usuarioDAO;
    }

    public AtencionDAO getAtencionDAO() {
        return atencionDAO;
    }

    public TransaccionDAO getTransaccionDAO() {
        return transaccionDAO;
    }


}