package com.reto.modelo;

/**
 * Representa un usuario registrado en la aplicación del polideportivo.
 *
 * @author Equipo AEK (Unax Villaseca, Kerman Solana y Oihan Callao)
 * @version 1.0
 */
public class Usuario {

    /** Longitud mínima exigida para la contraseña de un usuario. */
    public static final int LONGITUD_MINIMA_CONTRASENA = 4;

    private final String nombre;
    private final String contrasena;

    /**
     * Crea un usuario validando su nombre y contraseña.
     * <p>
     * Los espacios en blanco al inicio y al final del nombre se eliminan automáticamente.
     *
     * @param nombre     nombre identificativo del usuario; no puede ser {@code null} ni estar en blanco
     * @param contrasena clave de acceso; debe tener al menos {@value #LONGITUD_MINIMA_CONTRASENA} caracteres
     * @throws IllegalArgumentException si {@code nombre} es {@code null} o está en blanco,
     *                                  o si {@code contrasena} es {@code null} o tiene menos de {@value #LONGITUD_MINIMA_CONTRASENA} caracteres
     */
    public Usuario(String nombre, String contrasena) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (contrasena == null || contrasena.length() < LONGITUD_MINIMA_CONTRASENA) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener al menos " + LONGITUD_MINIMA_CONTRASENA + " caracteres");
        }
        this.nombre = nombre.trim();
        this.contrasena = contrasena;
    }

    /** {@return nombre del usuario, sin espacios al principio ni al final} */
    public String getNombre() {
        return nombre;
    }

    /**
     * Verifica si la contraseña proporcionada coincide exactamente con la del usuario,
     * distinguiendo mayúsculas y minúsculas.
     *
     * @param intento contraseña a comprobar; puede ser {@code null}
     * @return {@code true} si coincide exactamente; {@code false} si es distinta o {@code null}
     */
    public boolean comprobarContrasena(String intento) {
        return contrasena.equals(intento);
    }

    /**
     * Comprueba si el nombre del usuario coincide con el indicado, ignorando mayúsculas,
     * minúsculas y espacios en los extremos.
     *
     * @param otroNombre nombre a comparar; puede ser {@code null}
     * @return {@code true} si los nombres coinciden; {@code false} si no coinciden o {@code otroNombre} es {@code null}
     */
    public boolean tieneNombre(String otroNombre) {
        return otroNombre != null && nombre.equalsIgnoreCase(otroNombre.trim());
    }

    @Override
    public String toString() {
        return nombre;
    }
}