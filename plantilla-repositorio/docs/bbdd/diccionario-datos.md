# Diccionario de datos

<!-- LAB 03: una sección por cada tabla de la base de datos, con TODAS sus
     columnas. El ejemplo es genérico: sustituidlo por vuestras tablas. -->

## Tabla `CIUDAD`

Guarda las personas registradas en la aplicación.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_ciudad | INT |  | PK | AUTO_INCREMENT | Identificador único de la ciudad |
| NomCiudad | VARCHAR(100) | No |  | UNIQUE | Nombre de la ciudad. No se puede repetir ni quedar vacío. |
| UbGeo | VARCHAR(255) | No | |  | Información sobre la ubicación geográfica. |


## Tabla `EVENTO_DEPORTIVO`


Contiene la información general de cada evento deportivo y la ciudad en la que se organiza.


| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdEventoDep| INT |  | PK | AUTO_INCREMENT | Identificador único del evento.|
| Nombre | varchar(100) | No | | | Nombre del evento deportivo. |
| Deporte | varchar(60) | No | | | Disciplina deportiva del evento. |
| Id_Ciudad | INT | No | FK → ciudad.id_ciudad | ON DELETE RESTRICT / ON UPDATE CASCADE | Ciudad a la que pertenece el evento; referencia CIUDAD(IdCiudad).

|

## Tabla `EDICION`
Permite registrar las distintas ediciones de un evento deportivo, identificándolas por su fecha.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
|IdEdicion |INT | |PK | AUTO_INCREMENT|Identificador único de la edición.|
|Fecha |DATE | No| | |Fecha en la que se celebra la edición. |
|IdEventoDep|INT |No |FK→ evento_deportivo.idEventoDep | |Evento deportivo al que pertenece; referencia EVENTO_DEPORTIVO(IdEventoDep). |

## Tabla `INSCRIPCION`
Registra las inscripciones realizadas para una edición concreta de un evento.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
|Id_Inscripcion |INT | |PK | AUTO_INCREMENT|Identificador único de la inscripción.|
|Estado |ENUM('Pendiente','Confirmada','Rechazada','Cancelada'),  | No| |DEFAULT 'Pendiente'|Situación actual de la inscripción. Si no se indica, queda Pendiente. |
|NDorsal|INT |No ||UNIQUE|Número de dorsal. En el diseño actual no puede repetirse en toda la tabla.|
|IdEdicion|INT |No |FK→ edicion.idEdicion | |Edición para la que se realiza la inscripción; referencia EDICION(IdEdicion). |

## Tabla `DEPORTISTAS`
Almacena los datos personales básicos de los deportistas y la inscripción relacionada.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
|DNI |VARCHAR(9) | |PK | AUTO_INCREMENT|Documento identificativo del deportista.|
|Nombre |VARCHAR(100)  | No| ||Nombre del deportista. |
|Edad|INT |No ||CHECK 0–100|Edad del deportista; debe estar entre 0 y 100 años.|
|Genero|VARCHAR(20) |No | | |Género indicado para el deportista. |
|Telefono|VARCHAR(20) |No | | |Teléfono de contacto; puede quedar sin informar. |
| IdInscripcion| INT | No | FK | --- | Inscripción relacionada; referencia INSCRIPCION(IdInscripcion). |

## Tabla `TIEMPO_RENDIMIENTO`

Guarda el tiempo registrado y la posición obtenida para una inscripción.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| IdTiempoRend | INT |  | PK | AUTO_INCREMENT | Identificador único del registro de rendimiento. |
| Tiempo | TIME | No |  |  | Tiempo empleado o registrado. |
| FechaRegis | DATE | No | |DEFAULT CURRENT_DATE| Fecha de registro; por defecto toma la fecha actual. |
| Posicion | INT | NO | --- | UNIQUE,CHECK > 0| Posición obtenida; debe ser positiva y no repetirse en toda la tabla. |
| IdInscripcion | INT | NO | FK | UNIQUE | Inscripción a la que corresponde el resultado; referencia |