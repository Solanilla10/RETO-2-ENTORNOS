package com.reto.app;

import com.reto.modelo.Pista;
import com.reto.modelo.Reserva;
import com.reto.modelo.Usuario;
import com.reto.servicio.GestorReservas;
import com.reto.servicio.GestorUsuarios;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Punto de entrada y controlador de la interfaz de consola para la aplicación
 * de gestión y reserva de pistas del polideportivo.
 *
 * @author Equipo AEK (Unax Villaseca, Kerman Solana y Oihan Callao)
 * @version 1.0
 */
public class Main {

    private static final Scanner SC = new Scanner(System.in);
    private static final GestorUsuarios USUARIOS = new GestorUsuarios();
    private static final GestorReservas RESERVAS = new GestorReservas();

    /**
     * Constructor privado para evitar la instanciación de esta clase utilitaria.
     */
    private Main() {
        // Solo se usa el método main.
    }

    /**
     * Inicia el bucle principal de la aplicación por consola y gestiona
     * la navegación hasta que el usuario selecciona salir.
     *
     * @param args argumentos de la línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            boolean sesion = USUARIOS.haySesionIniciada();
            int opcionSalir = mostrarMenuPrincipal(sesion);
            int opcion = Teclado.leerEntero(SC, "Opción: ", 1, opcionSalir);
            if (opcion == opcionSalir) {
                salir = true;
            } else {
                ejecutarOpcion(opcion);
            }
        }
        System.out.println("¡Hasta pronto!");
    }

    /**
     * Muestra por consola las opciones del menú principal adaptadas al estado
     * de la sesión del usuario.
     *
     * @param sesionIniciada {@code true} si hay un usuario autenticado; {@code false} en caso contrario
     * @return el número correspondiente a la opción de salir del menú mostrado ({@code 4} o {@code 7})
     */
    public static int mostrarMenuPrincipal(boolean sesionIniciada) {
        System.out.println();
        System.out.println("=== POLIDEPORTIVO ===" + (sesionIniciada ? "  [" + USUARIOS.getUsuarioActivo() + "]" : ""));
        System.out.println("1. Registrar usuario");
        System.out.println("2. Iniciar sesión");
        System.out.println("3. Ver pistas");
        if (!sesionIniciada) {
            System.out.println("4. Salir");
            return 4;
        }
        System.out.println("4. Reservar pista");
        System.out.println("5. Mis reservas");
        System.out.println("6. Cerrar sesión");
        System.out.println("7. Salir");
        return 7;
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> registrar();
            case 2 -> iniciarSesion();
            case 3 -> verPistas();
            case 4 -> reservar();
            case 5 -> menuMisReservas();
            case 6 -> {
                USUARIOS.cerrarSesion();
                System.out.println("Sesión cerrada.");
            }
            default -> System.out.println("Opción no válida.");
        }
    }

    private static void registrar() {
        String nombre = Teclado.leerTexto(SC, "Nombre: ");
        String contrasena = Teclado.leerTexto(SC, "Contraseña: ");
        try {
            if (USUARIOS.registrarUsuario(nombre, contrasena)) {
                System.out.println("Usuario registrado. Ya puedes iniciar sesión.");
            } else {
                System.out.println("No se ha podido registrar: el nombre ya existe o no quedan plazas.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Datos no válidos: " + e.getMessage());
        }
    }

    private static void iniciarSesion() {
        String nombre = Teclado.leerTexto(SC, "Nombre: ");
        String contrasena = Teclado.leerTexto(SC, "Contraseña: ");
        if (USUARIOS.iniciarSesion(nombre, contrasena)) {
            System.out.println("Bienvenido/a, " + USUARIOS.getUsuarioActivo() + ".");
        } else {
            System.out.println("Usuario o contraseña incorrectos.");
        }
    }

    private static void verPistas() {
        for (Pista p : RESERVAS.listarPistas()) {
            System.out.println(p);
        }
    }

    private static void reservar() {
        verPistas();
        int idPista = Teclado.leerEntero(SC, "Pista: ", 1, Integer.MAX_VALUE);
        LocalDate fecha = Teclado.leerFecha(SC, "Fecha (dd/mm/aaaa): ");
        Pista pista = RESERVAS.buscarPista(idPista);
        if (pista != null) {
            System.out.println("Horas libres: " + RESERVAS.horasLibres(pista, fecha));
        }
        int hora = Teclado.leerEntero(SC, "Hora: ", 0, 23);
        try {
            Reserva r = RESERVAS.reservar(USUARIOS.getUsuarioActivo(), idPista, fecha, hora);
            if (r == null) {
                System.out.println("No se puede: la pista está ocupada o ya tienes "
                        + GestorReservas.MAX_RESERVAS_DIA + " reservas ese día.");
            } else {
                System.out.println("Reserva hecha: " + r);
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void menuMisReservas() {
        Usuario u = USUARIOS.getUsuarioActivo();
        boolean volver = false;
        while (!volver) {
            System.out.println();
            System.out.println("--- MIS RESERVAS ---");
            System.out.println("1. Ver mis reservas");
            System.out.println("2. Cancelar una reserva");
            System.out.println("3. Volver");
            int opcion = Teclado.leerEntero(SC, "Opción: ", 1, 3);
            switch (opcion) {
                case 1 -> {
                    List<Reserva> lista = RESERVAS.reservasDe(u);
                    if (lista.isEmpty()) {
                        System.out.println("No tienes reservas.");
                    }
                    lista.forEach(System.out::println);
                    System.out.printf("Gasto total: %.2f €%n", RESERVAS.gastoTotal(u));
                }
                case 2 -> {
                    int id = Teclado.leerEntero(SC, "Número de reserva: ", 1, Integer.MAX_VALUE);
                    System.out.println(RESERVAS.cancelarReserva(u, id)
                            ? "Reserva cancelada." : "No tienes ninguna reserva con ese número.");
                }
                default -> volver = true;
            }
        }
    }
}