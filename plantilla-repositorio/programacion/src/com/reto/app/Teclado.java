package com.reto.app;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Clase de utilidades para la lectura y validación de datos desde la entrada estándar.
 * Proporciona métodos estáticos para capturar números enteros acotados, cadenas de texto y fechas con formato específico.
 *
 * @author Alberto-López
 * @version 1.0
 */
public final class Teclado {

    /**
     * Formateador de fecha estándar utilizado en la aplicación ({@code dd/MM/yyyy}).
     */
    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Teclado() {
        // Clase de utilidades: no se crean objetos.
    }

    /**
     * Solicita y lee un número entero por consola hasta que se introduce un valor válido dentro del rango indicado.
     *
     * @param sc      flujo de entrada desde el que se lee la respuesta del usuario
     * @param mensaje texto que se muestra por consola antes de leer el dato
     * @param min     valor mínimo permitido (incluido)
     * @param max     valor máximo permitido (incluido)
     * @return el número entero introducido por el usuario dentro de {@code [min, max]}
     * @throws IllegalArgumentException si {@code min} es mayor que {@code max}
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
     * Muestra un mensaje por consola y lee una línea de texto eliminando los espacios en blanco laterales.
     *
     * @param sc      flujo de entrada desde el que se lee la línea
     * @param mensaje texto que se muestra por consola antes de leer el dato
     * @return la cadena introducida por el usuario sin espacios al principio ni al final
     */
    public static String leerTexto(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    /**
     * Solicita y lee una fecha por consola hasta que el usuario la introduce con el formato {@code dd/MM/yyyy}.
     *
     * @param sc      flujo de entrada desde el que se lee la fecha
     * @param mensaje texto que se muestra por consola antes de leer el dato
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
