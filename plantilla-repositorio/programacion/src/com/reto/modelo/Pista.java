package com.reto.modelo;

import java.util.Locale;

/**
 * Representa una pista deportiva disponible para alquiler en una instalación.
 * Almacena su identificador único, la disciplina deportiva asociada y la tarifa aplicada por hora de uso.
 *
 * @author Fausto-Morocho
 * @version 1.0
 */
public class Pista {

    private final int id;
    private final String deporte;
    private final double precioHora;

    /**
     * Construye una nueva instancia de {@code Pista} validando sus datos iniciales.
     *
     * @param id         Identificador numérico único de la pista; debe ser un número entero mayor que 0.
     * @param deporte    Nombre de la disciplina deportiva; no puede ser {@code null} ni estar vacío o compuesto solo por espacios en blanco.
     * @param precioHora Tarifa de alquiler por hora en euros; debe ser un valor mayor o igual a 0.0.
     * @throws IllegalArgumentException Si {@code id} es menor o igual a 0, si {@code deporte} es {@code null} o está en blanco, o si {@code precioHora} es negativo.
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

    /**
     * Obtiene el identificador único de la pista.
     *
     * @return El identificador numérico de la pista (siempre un entero positivo mayor que 0).
     */
    public int getId() {
        return id;
    }

    /**
     * Obtiene el nombre del deporte al que está destinada la pista.
     *
     * @return Una cadena de texto con el nombre del deporte (nunca {@code null} ni vacía).
     */
    public String getDeporte() {
        return deporte;
    }

    /**
     * Obtiene la tarifa por hora de alquiler de la pista.
     *
     * @return El precio por hora en euros (un valor mayor o igual a 0.0).
     */
    public double getPrecioHora() {
        return precioHora;
    }

    /**
     * Devuelve una representación textual resumida de la pista con formato español.
     *
     * @return Cadena con el formato {@code "Pista <id> · <deporte> · <precioHora> €/h"}, utilizando coma decimal (nunca {@code null}).
     */
    @Override
    public String toString() {
        return String.format(Locale.forLanguageTag("es-ES"), "Pista %d · %s · %.2f €/h", id, deporte, precioHora);
    }
}