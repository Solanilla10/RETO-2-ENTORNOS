package com.reto.modelo;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Representa la reserva de una pista deportiva realizada por un usuario
 * para una fecha y franja horaria concretas.
 * <p>
 * Un usuario puede realizar múltiples reservas y una pista puede recibir múltiples
 * reservas en distintas fechas u horas.
 *
 * @author Equipo AEK (Unax Villaseca, Kerman Solana y Oihan Callao)
 * @version 1.0
 */
public class Reserva {

    /** Hora de apertura del polideportivo (primera hora reservable). */
    public static final int HORA_APERTURA = 9;

    /** Hora de cierre del polideportivo (no reservable; la última hora válida es {@code HORA_CIERRE - 1}). */
    public static final int HORA_CIERRE = 21;

    private static int siguienteId = 1;

    private final int id;
    private final Usuario usuario;
    private final Pista pista;
    private final LocalDate fecha;
    private final int hora;

    /**
     * Crea una reserva asignándole automáticamente un identificador correlativo.
     *
     * @param usuario usuario titular de la reserva; no puede ser {@code null}
     * @param pista   pista deportiva reservada; no puede ser {@code null}
     * @param fecha   fecha de la reserva; no puede ser {@code null}
     * @param hora    hora de inicio de la reserva, entre {@value #HORA_APERTURA} y 20 (inclusive)
     * @throws NullPointerException     si {@code usuario}, {@code pista} o {@code fecha} son {@code null}
     * @throws IllegalArgumentException si {@code hora} es menor que {@value #HORA_APERTURA} o mayor o igual que {@value #HORA_CIERRE}
     */
    public Reserva(Usuario usuario, Pista pista, LocalDate fecha, int hora) {
        this.usuario = Objects.requireNonNull(usuario, "usuario");
        this.pista = Objects.requireNonNull(pista, "pista");
        this.fecha = Objects.requireNonNull(fecha, "fecha");
        if (hora < HORA_APERTURA || hora >= HORA_CIERRE) {
            throw new IllegalArgumentException(
                    "La hora debe estar entre " + HORA_APERTURA + " y " + (HORA_CIERRE - 1) + ": " + hora);
        }
        this.hora = hora;
        this.id = siguienteId++;
    }

    /** {@return identificador único autogenerado de la reserva} */
    public int getId() {
        return id;
    }

    /** {@return usuario titular de la reserva} */
    public Usuario getUsuario() {
        return usuario;
    }

    /** {@return pista deportiva asociada a la reserva} */
    public Pista getPista() {
        return pista;
    }

    /** {@return fecha programada para la reserva} */
    public LocalDate getFecha() {
        return fecha;
    }

    /** {@return hora de inicio de la reserva (entre {@value #HORA_APERTURA} y 20)} */
    public int getHora() {
        return hora;
    }

    /** {@return importe de la reserva en euros, correspondiente al precio por hora de la pista} */
    public double getPrecio() {
        return pista.getPrecioHora();
    }

    /**
     * Comprueba si esta reserva coincide exactamente con la pista, fecha y hora indicadas.
     *
     * @param otraPista pista a comprobar; no puede ser {@code null}
     * @param otraFecha fecha a comprobar; no puede ser {@code null}
     * @param otraHora  hora a comprobar
     * @return {@code true} si coincide el identificador de la pista, la fecha y la hora; {@code false} en caso contrario
     */
    public boolean ocupa(Pista otraPista, LocalDate otraFecha, int otraHora) {
        return pista.getId() == otraPista.getId() && fecha.equals(otraFecha) && hora == otraHora;
    }

    @Override
    public String toString() {
        return "#" + id + " · " + pista.getDeporte() + " (pista " + pista.getId() + ") · "
                + fecha + " a las " + hora + ":00";
    }
}