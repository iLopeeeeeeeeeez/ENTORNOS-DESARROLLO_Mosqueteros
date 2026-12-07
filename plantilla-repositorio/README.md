# RETO · RockTheSport

Tras analizar todo el proceso de una competición deportiva y las labores de gestión, la plataforma se ha diseñado para cubrir las carencias operativas de dos perfiles de usuario distintos.

Por un lado, los deportistas pueden consultar los detalles clave de cada prueba (fecha, ubicación, precio, dificultad o seguridad), inscribirse online, seguir el estado de su solicitud y revisar sus marcas y clasificación final.

Por otro lado, los organizadores disponen de herramientas para crear eventos por ediciones y ciudades, controlar el aforo disponible y gestionar las inscripciones validándolas y asignando dorsales.

Finalmente, los oganizadores también se encarga de publicar y registrar los resultados oficiales de cada carrera en el sistema.

## Equipo

| Integrante | Usuario Git | Responsabilidad principal |
| --- | --- | --- |
| Ivan Garzon | @Pro-Ivan23 |  Web / Coordinación |
| Alberto Lopéz | @iLopeeeeeeeeeez | BBDD |
| Fausto Morocho | @FaustoMorocho5| Programación |

## Índice de la documentación

- [Programación (Java)](docs/programacion/README.md)
- [Base de datos](docs/bbdd/README.md)
- [Web (HTML y CSS)](docs/web/README.md)
- [Decisiones técnicas](docs/decisiones-tecnicas.md)
- [Pendientes, errores conocidos y mejoras](docs/pendientes.md)
- [Trazabilidad entre módulos](docs/trazabilidad.md)
- [Evidencias de Git](evidencias/git/proceso.md)

## Estructura del repositorio

<!-- Si vuestro código está en otras carpetas, corregid esta tabla. -->

| Carpeta | Contenido |
| --- | --- |
| `programacion/` | Código fuente Java |
| `bbdd/sql/` | Scripts SQL, numerados por orden de ejecución |
| `web/` | Páginas HTML y hojas de estilo |
| `docs/` | Documentación técnica |
| `evidencias/` | Historiales Git, revisiones y auditoría |

## Cómo empezar

<!-- LAB 05: completad este apartado con las dependencias reales. -->

### Requisitos

| Herramienta | Versión | Para qué |
| --- | --- | --- |
| JDK | 21 | Compilar y ejecutar la aplicación |
| MySQL Workbench | 8.0.46 | Base de datos |
| <Conector JDBC> | <...> | Conexión de Java con la base de datos |
| Navegador web | Actual | Ver la web |

### Orden de puesta en marcha

1. Crear la base de datos: ver [guía de reconstrucción](docs/bbdd/README.md).
2. <Abrir el proyecto Java en Eclipse y configurar la conexión en ...>
3. Abrir web/index.html en el navegador.

### Dependencias entre partes

<Qué parte necesita a cuál. Ejemplo: la aplicación Java no arranca sin la base de datos creada.>
