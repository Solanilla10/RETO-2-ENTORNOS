package com.reto.servicio;

import com.reto.modelo.Pista;
import com.reto.modelo.Reserva;
import com.reto.modelo.Usuario;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gestiona el catálogo de pistas deportivas y las operaciones de consulta,
 * creación y cancelación de reservas en memoria.
 *
 * @author Equipo AEK (Unax Villaseca, Kerman Solana y Oihan Callao)
 * @version 1.0
 */
public class GestorReservas {

    /** Número máximo de reservas que un mismo usuario puede tener en un mismo día. */
    public static final int MAX_RESERVAS_DIA = 2;

    private final List<Pista> pistas = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();

    /**
     * Inicializa el gestor cargando las pistas deportivas predeterminadas del polideportivo.
     */
    public GestorReservas() {
        // TODO: cargar el catálogo inicial de pistas desde un fichero de configuración o base de datos
        pistas.add(new Pista(1, "Pádel", 8.0));
        pistas.add(new Pista(2, "Pádel", 8.0));
        pistas.add(new Pista(3, "Frontón", 5.5));
        pistas.add(new Pista(4, "Tenis", 0.0));
    }

    /**
     * Devuelve todas las pistas disponibles en el polideportivo.
     *
     * @return lista inmodificable con las pistas registradas
     */
    public List<Pista> listarPistas() {
        return Collections.unmodifiableList(pistas);
    }

    /**
     * Busca una pista deportiva por su identificador numérico.
     *
     * @param id identificador de la pista a buscar
     * @return la {@link Pista} correspondiente, o {@code null} si no existe ninguna con ese identificador
     */
    public Pista buscarPista(int id) {
        for (Pista p : pistas) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    /**
     * Obtiene las horas disponibles para reservar una pista en una fecha concreta,
     * dentro del horario comprendido entre {@link Reserva#HORA_APERTURA} y {@link Reserva#HORA_CIERRE}.
     *
     * @param pista pista deportiva a consultar; no puede ser {@code null}
     * @param fecha fecha a consultar; no puede ser {@code null}
     * @return lista ordenada de horas libres (de 9 a 20), o una lista vacía si la fecha es anterior a hoy
     *         o todas las horas están ocupadas
     */
    public List<Integer> horasLibres(Pista pista, LocalDate fecha) {
        List<Integer> libres = new ArrayList<>();
        if (fecha.isBefore(LocalDate.now())) {
            return libres;
        }
        for (int h = Reserva.HORA_APERTURA; h < Reserva.HORA_CIERRE; h++) {
            if (!estaOcupada(pista, fecha, h)) {
                libres.add(h);
            }
        }
        return libres;
    }

    /**
     * Registra una nueva reserva para un usuario en la pista, fecha y hora indicadas.
     *
     * @param usuario usuario que realiza la reserva; debe haber iniciado sesión (no {@code null})
     * @param idPista identificador de la pista deseada
     * @param fecha   fecha de la reserva; no puede ser {@code null} ni anterior a la fecha actual
     * @param hora    hora de inicio, entre {@link Reserva#HORA_APERTURA} (9) y 20 (inclusive)
     * @return la {@link Reserva} creada, o {@code null} si la pista ya está ocupada a esa hora
     *         o si el usuario ya alcanzó el límite de {@value #MAX_RESERVAS_DIA} reservas ese día
     * @throws IllegalStateException    si {@code usuario} es {@code null} (no hay sesión iniciada)
     * @throws IllegalArgumentException si no existe ninguna pista con {@code idPista}, si {@code fecha} es anterior a hoy,
     *                                  o si {@code hora} está fuera del horario de apertura
     */
    public Reserva reservar(Usuario usuario, int idPista, LocalDate fecha, int hora) {
        if (usuario == null) {
            throw new IllegalStateException("Hay que iniciar sesión para reservar");
        }
        Pista pista = buscarPista(idPista);
        if (pista == null) {
            throw new IllegalArgumentException("No existe la pista " + idPista);
        }
        if (fecha.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No se puede reservar en una fecha pasada: " + fecha);
        }
        if (hora < Reserva.HORA_APERTURA || hora >= Reserva.HORA_CIERRE) {
            throw new IllegalArgumentException("Hora fuera del horario: " + hora);
        }
        if (estaOcupada(pista, fecha, hora)) {
            return null;
        }
        if (contarReservasDelDia(usuario, fecha) >= MAX_RESERVAS_DIA) {
            return null;
        }
        Reserva r = new Reserva(usuario, pista, fecha, hora);
        reservas.add(r);
        return r;
    }

    /**
     * Obtiene todas las reservas activas pertenecientes a un usuario.
     *
     * @param usuario usuario cuyas reservas se desean consultar; puede ser {@code null}
     * @return lista con las reservas del usuario en orden de creación, o una lista vacía si no tiene reservas
     *         o {@code usuario} es {@code null}
     */
    public List<Reserva> reservasDe(Usuario usuario) {
        List<Reserva> resultado = new ArrayList<>();
        for (Reserva r : reservas) {
            if (r.getUsuario() == usuario) {
                resultado.add(r);
            }
        }
        return resultado;
    }

    /**
     * Cancela y elimina una reserva existente si pertenece al usuario indicado.
     *
     * @param usuario   usuario propietario de la reserva; puede ser {@code null}
     * @param idReserva identificador de la reserva a cancelar
     * @return {@code true} si la reserva existía, pertenecía al usuario y fue cancelada;
     *         {@code false} si no existe o pertenece a otro usuario
     */
    public boolean cancelarReserva(Usuario usuario, int idReserva) {
        for (Reserva r : reservas) {
            if (r.getId() == idReserva && r.getUsuario() == usuario) {
                reservas.remove(r);
                return true;
            }
        }
        return false;
    }

    /**
     * Calcula el importe económico total acumulado de todas las reservas de un usuario.
     *
     * @param usuario usuario del que se calcula el gasto; puede ser {@code null}
     * @return suma del precio de todas sus reservas en euros, o {@code 0.0} si no tiene reservas o es {@code null}
     */
    public double gastoTotal(Usuario usuario) {
        double total = 0;
        for (Reserva r : reservasDe(usuario)) {
            total += r.getPrecio();
        }
        return total;
    }

    private boolean estaOcupada(Pista pista, LocalDate fecha, int hora) {
        for (Reserva r : reservas) {
            if (r.ocupa(pista, fecha, hora)) {
                return true;
            }
        }
        return false;
    }

    private int contarReservasDelDia(Usuario usuario, LocalDate fecha) {
        int n = 0;
        for (Reserva r : reservasDe(usuario)) {
            if (r.getFecha().equals(fecha)) {
                n++;
            }
        }
        return n;
    }
}
