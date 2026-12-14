# Trazabilidad de una funcionalidad
| Nombre | Módulo | Ubicación | Función a tratar|

| Tabla INSCRIPCION | BBDD | [01-esquema.sql](../bbdd/sql/01-esquema.sql) | Inscribirse a una edición deportiva |

**Funcionalidad:** Inscripción de un deportista a una edición deportiva.

| Capa | Elemento | Detalle |
| --- | --- | --- |
| Web | web/ | Interfaz web desde la que se consulta la información de los eventos deportivos. |
| Java | programacion/src/ | Gestiona las operaciones relacionadas con el programa. |
| BBDD | Tabla INSCRIPCION | Almacena el identificador de inscripción, estado, dorsal y edición a la que pertenece. |

## Recorrido

El usuario consulta los eventos deportivos disponibles y selecciona una edición. La aplicación gestiona la inscripción y almacena los datos correspondientes en la base de datos. La tabla INSCRIPCION registra la inscripción con un estado inicial con valor de Pendiente. Si se produce algún error al guardar los datos, la inscripción no se completa correctamente.
