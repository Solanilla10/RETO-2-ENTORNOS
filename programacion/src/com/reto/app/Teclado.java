package com.reto.app;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Utilidad para leer y validar datos introducidos por el usuario a través de la consola.
 *
 * @author Equipo AEK (Unax Villaseca, Kerman Solana y Oihan Callao)
 * @version 1.0
 */
public final class Teclado {

    /** Formato de fecha esperado en la entrada por consola ({@code dd/MM/yyyy}). */
    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /**
     * Constructor privado para evitar la instanciación de esta clase utilitaria.
     */
    private Teclado() {
        // Clase de utilidades: no se crean objetos.
    }

    /**
     * Solicita un número entero por consola y repite la petición hasta que el usuario
     * introduce un valor numérico dentro del rango indicado.
     *
     * @param sc      flujo de entrada desde el que se lee la línea; no puede ser {@code null}
     * @param mensaje texto que se muestra al usuario antes de cada lectura
     * @param min     valor mínimo aceptado (inclusive)
     * @param max     valor máximo aceptado (inclusive)
     * @return el número entero válido introducido por el usuario, entre {@code min} y {@code max}
     * @throws IllegalArgumentException si {@code min > max}
     */
    public static int leerEntero(Scanner sc, String mensaje, int min, int max) {
        if (min > max) {
            throw new IllegalArgumentException("Rango vacío: " + min + " > " + max);
        }
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                int n = Integer.parseInt(linea);
                if (n >= min && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // Texto no numérico: se trata igual que un número fuera de rango.
            }
            System.out.println("Escribe un número entre " + min + " y " + max + ".");
        }
    }

    /**
     * Muestra un mensaje por consola y lee una línea de texto eliminando
     * los espacios en blanco al principio y al final.
     *
     * @param sc      flujo de entrada desde el que se lee la línea; no puede ser {@code null}
     * @param mensaje texto que se muestra al usuario antes de leer
     * @return la cadena introducida sin espacios iniciales ni finales (puede estar vacía)
     */
    public static String leerTexto(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    /**
     * Solicita una fecha por consola y repite la petición hasta que el usuario
     * introduce una fecha válida con el formato {@code dd/MM/yyyy}.
     *
     * @param sc      flujo de entrada desde el que se lee la línea; no puede ser {@code null}
     * @param mensaje texto que se muestra al usuario antes de cada lectura
     * @return la fecha válida introducida como objeto {@link LocalDate}
     */
    public static LocalDate leerFecha(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(sc.nextLine().trim(), FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                System.out.println("Fecha no válida. Usa el formato dd/mm/aaaa, por ejemplo 27/11/2026.");
            }
        }
    }
}