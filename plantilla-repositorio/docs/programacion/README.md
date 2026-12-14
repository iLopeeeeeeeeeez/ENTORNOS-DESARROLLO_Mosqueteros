# Documentación de Programación

## Clases principales

| Clase | Paquete | Responsabilidad |
| --- | --- | --- |
| GestorUsuarios | com.reto.servicio | Alta, búsqueda y baja de usuarios |
| GestorReservas| com.reto.servicio |  precios , búsqueda y cancelacion de reservas |
| Pista | com.reto.modelo | Representa una pista deportiva disponible para alquiler en una instalación. |
| Reserva | com.reto.modelo | Representa la reserva de una pista deportiva realizada por un usuario en una fecha y hora concretas. |
| Usuario| com.reto.modelo | Representa un usuario del sistema con su nombre identificativo y su contraseña. |
|Main | com.reto.app | Punto de entrada de la aplicación de gestión del polideportivo por consola. |
| Teclado | com.reto.app | Proporciona métodos estáticos para capturar números enteros acotados, cadenas de texto y fechas con formato específico. |




## Cómo generar el Javadoc

1. En Eclipse: *Project → Generate Javadoc…*
2. Javadoc command: `<ruta-del-JDK>/bin/javadoc`
3. Visibilidad: *Protected*.
4. Destination: `docs/programacion/javadoc`
5. *Extra Javadoc options*: `-encoding UTF-8 -charset UTF-8 -docencoding UTF-8`
6. Abrir `docs/programacion/javadoc/index.html` en el navegador.

Alternativa desde terminal, en la raíz del repositorio:

```bash
javadoc -d docs/programacion/javadoc -sourcepath programacion/src -subpackages <paquete-raiz> -encoding UTF-8 -charset UTF-8 -docencoding UTF-8
```

## Tareas pendientes en el código

Los TODO se ven en la vista *Tasks* de Eclipse (*Window → Show View → Tasks*). La lista consolidada y clasificada está en [pendientes.md](../pendientes.md).
