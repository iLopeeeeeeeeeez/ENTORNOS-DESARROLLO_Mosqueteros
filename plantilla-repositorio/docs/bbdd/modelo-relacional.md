## Modelo relacional 

CIUDAD (IdCiudad PK, NomCiudad UNIQUE, UbGeo)

EVENTO_DEPORTIVO (IdEventoDep PK, Nombre, Deporte, IdCiudad FK → CIUDAD.IdCiudad)

EDICION (IdEdicion PK, Fecha, IdEventoDep FK → EVENTO_DEPORTIVO.IdEventoDep)

INSCRIPCION (IdInscripcion PK, Estado, NDorsal UNIQUE, IDEdicion FK → EDICION.IdEdicion)

DEPORTISTAS (DNI PK, Nombre, Edad, Genero, Telefono, IdInscripcion FK → INSCRIPCION.IdInscripcion)

TIEMPO_RENDIMIENTO (IdTiempoRend PK, Tiempo, FechaRegis, Posicion UNIQUE, IdInscripcion FK → INSCRIPCION.IdInscripcion UNIQUE)
```

## DIAGRAMA E-R

| Relación | Cardinalidad | Lectura en los dos sentidos | Al borrar |
|---|---|---|---|
| CIUDAD – EVENTO_DEPORTIVO | 1:N | Una ciudad puede tener varios eventos; cada evento pertenece a una ciudad. | RESTRICT |
| EVENTO_DEPORTIVO – EDICION | 1:N | Un evento puede tener varias ediciones; cada edición pertenece a un evento. | RESTRICT |
| EDICION – INSCRIPCION | 1:N | Una edición puede tener muchas inscripciones; cada inscripción pertenece a una edición. | RESTRICT |
| INSCRIPCION – DEPORTISTAS | 1:N | Una inscripción puede estar asociada a varios deportistas; cada deportista tiene una inscripción. | RESTRICT |
| INSCRIPCION – TIEMPO_RENDIMIENTO | 1:1 | Una inscripción puede tener un registro de rendimiento; cada registro pertenece a una inscripción. | RESTRICT |

## Transformación desde el modelo E-R

Las entidades principales del modelo E-R se han convertido en tablas del modelo relacional: CIUDAD, EVENTO_DEPORTIVO, EDICION, INSCRIPCION, DEPORTISTAS y TIEMPO_RENDIMIENTO.

Las relaciones 1:N se han transformado añadiendo claves foráneas en las tablas correspondientes:

- La relación entre CIUDAD y EVENTO_DEPORTIVO se representa mediante IdCiudad.
- La relación entre EVENTO_DEPORTIVO y EDICION se representa mediante IdEventoDep.
- La relación entre EDICION e INSCRIPCION se representa mediante IDEdicion.
- La relación entre INSCRIPCION y DEPORTISTAS se representa mediante IdInscripcion.
- La relación 1:1 entre INSCRIPCION y TIEMPO_RENDIMIENTO se representa mediante IdInscripcion, que es clave foránea y además UNIQUE.

También se han añadido restricciones UNIQUE y CHECK para evitar dorsales repetidos, posiciones duplicadas, edades fuera del rango permitido y tiempos negativos.

## Diagrama (Mermaid)

```mermaid
erDiagram
    CIUDAD ||--o{ EVENTO_DEPORTIVO : celebra
    EVENTO_DEPORTIVO ||--o{ EDICION : tiene
    EDICION ||--o{ INSCRIPCION : incluye
    INSCRIPCION ||--o{ DEPORTISTAS : asocia
    INSCRIPCION ||--o| TIEMPO_RENDIMIENTO : registra

    CIUDAD {
        int IdCiudad PK
        varchar NomCiudad UK
        varchar UbGeo
    }

    EVENTO_DEPORTIVO {
        int IdEventoDep PK
        varchar Nombre
        varchar Deporte
        int IdCiudad FK
    }

    EDICION {
        int IdEdicion PK
        date Fecha
        int IdEventoDep FK
    }

    INSCRIPCION {
        int IdInscripcion PK
        enum Estado
        int NDorsal UK
        int IDEdicion FK
    }

    DEPORTISTAS {
        varchar DNI PK
        varchar Nombre
        int Edad
        varchar Genero
        varchar Telefono
        int IdInscripcion FK
    }

    TIEMPO_RENDIMIENTO {
        int IdTiempoRend PK
        time Tiempo
        date FechaRegis
        int Posicion UK
        int IdInscripcion FK, UK
    }
    
```