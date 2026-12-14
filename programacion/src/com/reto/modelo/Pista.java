package com.reto.modelo;

import java.util.Locale;

/**
 * Representa una instalación deportiva disponible para reservar en el polideportivo.
 *
 * @author Equipo AEK (Unax Villaseca, Kerman Solana y Oihan Callao)
 * @version 1.0
 */
public class Pista {

    private final int id;
    private final String deporte;
    private final double precioHora;

    /**
     * Crea una nueva pista deportiva con su identificador, deporte y tarifa por hora.
     *
     * @param id         identificador único de la pista; debe ser mayor que 0
     * @param deporte    nombre del deporte que se practica en la pista; no puede ser nulo ni estar en blanco
     * @param precioHora precio del alquiler por hora, en euros; puede ser 0 si es gratuita, pero no negativo
     * @throws IllegalArgumentException si {@code id <= 0}, si {@code deporte} es {@code null} o está en blanco,
     *                                  o si {@code precioHora < 0}
     */
    public Pista(int id, String deporte, double precioHora) {
        if (id <= 0) {
            throw new IllegalArgumentException("El id debe ser positivo: " + id);
        }
        if (deporte == null || deporte.isBlank()) {
            throw new IllegalArgumentException("El deporte no puede estar vacío");
        }
        if (precioHora < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo: " + precioHora);
        }
        this.id = id;
        this.deporte = deporte;
        this.precioHora = precioHora;
    }

    /** {@return identificador numérico único de la pista} */
    public int getId() {
        return id;
    }

    /** {@return nombre del deporte asociado a la pista} */
    public String getDeporte() {
        return deporte;
    }

    /** {@return precio por hora de la pista, en euros (0.0 si es gratuita)} */
    public double getPrecioHora() {
        return precioHora;
    }

    @Override
    public String toString() {
        return String.format(Locale.forLanguageTag("es-ES"), "Pista %d · %s · %.2f €/h", id, deporte, precioHora);
    }
}