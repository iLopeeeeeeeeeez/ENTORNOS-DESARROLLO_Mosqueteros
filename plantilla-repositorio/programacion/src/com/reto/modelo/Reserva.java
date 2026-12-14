package com.reto.modelo;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Representa la reserva de una pista deportiva realizada por un usuario en una fecha y hora concretas.
 * Asigna un identificador único a cada reserva y valida que la hora esté dentro del horario de apertura.
 *
 * @author Fausto-Morocho
 * @version 1.0
 */
public class Reserva {

	/** Hora de apertura de las instalaciones (09:00). */
    public static final int HORA_APERTURA = 9;
    /** Hora de cierre de las instalaciones (21:00). */
    public static final int HORA_CIERRE = 21;

    /** Contador autoincremental para asignar identificadores únicos a cada reserva. */
    private static int siguienteId = 1;

    private final int id;
    private final Usuario usuario;
    private final Pista pista;
    private final LocalDate fecha;
    private final int hora;

    /**
     * Construye una nueva instancia de {@code Reserva} validando sus datos y asignándole un identificador único.
     *
     * @param usuario Usuario que realiza la reserva; no puede ser {@code null}.
     * @param pista   Pista deportiva reservada; no puede ser {@code null}.
     * @param fecha   Fecha de la reserva; no puede ser {@code null}.
     * @param hora    Hora de inicio en formato 24 horas; debe estar entre {@code HORA_APERTURA} (9) y {@code HORA_CIERRE - 1} (20).
     * @throws NullPointerException     Si {@code usuario}, {@code pista} o {@code fecha} son {@code null}.
     * @throws IllegalArgumentException Si {@code hora} es menor que {@code HORA_APERTURA} o mayor o igual que {@code HORA_CIERRE}.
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

    /**
     * Obtiene el identificador único de la reserva.
     *
     * @return El identificador numérico de la reserva (siempre un entero positivo mayor o igual a 1).
     */
    public int getId() {
        return id;
    }

    /**
     * Obtiene el usuario que realizó la reserva.
     *
     * @return El objeto {@code Usuario} asociado (nunca {@code null}).
     */
    public Usuario getUsuario() {
        return usuario;
    }

    /**
     * Obtiene la pista deportiva reservada.
     *
     * @return El objeto {@code Pista} reservado (nunca {@code null}).
     */
    public Pista getPista() {
        return pista;
    }

    /**
     * Obtiene la fecha programada para la reserva.
     *
     * @return La fecha de la reserva (nunca {@code null}).
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Obtiene la hora de inicio de la reserva.
     *
     * @return La hora en formato 24 horas (comprendida entre 9 y 20).
     */
    public int getHora() {
        return hora;
    }

    /**
     * Calcula el precio de la reserva según la tarifa por hora de la pista.
     *
     * @return El precio de la reserva en euros (mayor o igual a 0.0).
     */
    public double getPrecio() {
        return pista.getPrecioHora();
    }

    /**
     * Comprueba si esta reserva coincide en pista, fecha y hora con los datos indicados.
     *
     * @param otraPista Pista a comparar; no puede ser {@code null}.
     * @param otraFecha Fecha a comparar; si es {@code null} devolverá {@code false}.
     * @param otraHora  Hora de inicio a comparar en formato 24 horas.
     * @return {@code true} si la pista, la fecha y la hora coinciden; {@code false} en caso contrario.
     * @throws NullPointerException Si {@code otraPista} es {@code null}.
     */
    public boolean ocupa(Pista otraPista, LocalDate otraFecha, int otraHora) {
        return pista.getId() == otraPista.getId() && fecha.equals(otraFecha) && hora == otraHora;
    }

    /**
     * Devuelve una representación textual resumida de la reserva.
     *
     * @return Cadena con el formato {@code "#<id> · <deporte> (pista <idPista>) · <fecha> a las <hora>:00"} (nunca {@code null}).
     */
    @Override
    public String toString() {
        return "#" + id + " · " + pista.getDeporte() + " (pista " + pista.getId() + ") · "
                + fecha + " a las " + hora + ":00";
    }
}