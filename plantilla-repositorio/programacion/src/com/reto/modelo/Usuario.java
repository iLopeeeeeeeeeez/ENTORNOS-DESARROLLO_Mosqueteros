package com.reto.modelo;

/**
 * Representa un usuario del sistema con su nombre identificativo y su contraseña.
 * Garantiza que ambos datos cumplan las reglas básicas de validación en el momento de su creación.
 *
 * @author Fausto-Morocho
 * @version 1.0
 */
public class Usuario {

    /**
     * Longitud mínima permitida para la contraseña de un usuario.
     */
    public static final int LONGITUD_MINIMA_CONTRASENA = 4;

    private final String nombre;
    private final String contrasena;

    /**
     * Crea una nueva instancia de usuario validando su nombre y contraseña.
     *
     * @param nombre     nombre del usuario; no puede ser nulo ni estar en blanco
     * @param contrasena contraseña del usuario; debe tener al menos {@value #LONGITUD_MINIMA_CONTRASENA} caracteres
     * @throws IllegalArgumentException si el nombre está vacío/nulo o la contraseña no alcanza la longitud mínima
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

    /**
     * Obtiene el nombre del usuario.
     *
     * @return el nombre del usuario sin espacios en blanco al inicio ni al final
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Comprueba si la contraseña proporcionada coincide con la contraseña del usuario.
     *
     * @param intento contraseña que se desea verificar
     * @return {@code true} si la contraseña coincide exactamente; {@code false} en caso contrario
     */
    public boolean comprobarContrasena(String intento) {
        return contrasena.equals(intento);
    }

    /**
     * Comprueba si el usuario tiene el nombre indicado, ignorando mayúsculas, minúsculas y espacios laterales.
     *
     * @param otroNombre nombre con el que se desea comparar
     * @return {@code true} si ambos nombres coinciden; {@code false} si {@code otroNombre} es nulo o no coincide
     */
    public boolean tieneNombre(String otroNombre) {
        return otroNombre != null && nombre.equalsIgnoreCase(otroNombre.trim());
    }

    /**
     * Devuelve una representación en texto del usuario.
     *
     * @return el nombre del usuario
     */
    @Override
    public String toString() {
        return nombre;
    }
}
