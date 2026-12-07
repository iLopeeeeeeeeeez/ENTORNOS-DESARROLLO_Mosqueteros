# Estilos de la web



## Archivos CSS y orden de carga

1. `../CSS/rockthesport.css`: hoja de estilos única que contiene las variables globales en `:root`, el reset (`box-sizing`), los estilos base, el diseño de todas las secciones de la portada, tarjetas, tablas, formularios de autenticación y media queries adaptables.

## Variables

Las variables globales están declaradas en el selector `:root` al inicio de `../CSS/rockthesport.css`:

| Variable | Valor | Uso |
| :--- | :--- | :--- |
| `--fondo-principal` | `#10151E` | Fondo del `body`, sección portada (`#inicio`) e inputs de todos los formularios. |
| `--fondo-secundario` | `#172333` | Fondo de cabecera, tarjetas de eventos/deportes/pasos, formularios, tabla y pie de página. |
| `--fondo-tabla-hover` | `#22354D` | Fondo de las cabeceras (`<th>`) y del efecto `:hover` en filas de la tabla de calendario. |
| `--color-acento` | `#00D9FF` | Color principal para botones CTA (Call to Action) , bordes activos, encabezados de tabla y enlaces. |
| `--color-hover` | `#FF6B00` | Color de transición en `:hover` para botones de acción y enlaces de formulario. |
| `--borde-tarjeta` | `#2A3B50` | Contorno de las tarjetas en las secciones de eventos, deportes y pasos. |
| `--borde-input` | `#2A3B56` | Contorno de campos de entrada (`input`, `select`), cajas de formulario y filas de tabla. |
| `--texto-blanco` | `#FFFFFF` | Títulos principales, logotipo, texto de inputs y texto de botones en estado `:hover`. |
| `--texto-principal` | `#F5F7FA` | Color base del texto general de la página y etiquetas de formulario. |
| `--texto-secundario` | `#C1CDDA` | Párrafos descriptivos de portada y etiquetas de casillas de verificación (`checkbox`). |
| `--texto-placeholder` | `#6C7D93` | Texto de ayuda (`placeholder`) dentro de los campos de formulario. |
| `--texto-oscuro` | `#10151E` | Color de texto de alto contraste sobre botones con fondo `--color-acento`. |

## Clases reutilizables

| Clase | Dónde se usa | Qué hace |
| :--- | :--- | :--- |
| `.cabecera-principal` | `index.html` | Contenedor flex horizontal para el logo y el menú de navegación; pasa a columna en tablet/móvil. |
| `.btn-iniciar-sesion` | `index.html` | Botón destacado con fondo `--color-acento` y texto `--texto-oscuro` para el acceso al login desde el menú. |
| `.boton-principal` / `.boton-secundario` | `index.html` | Botones CTA de la portada (relleno `--color-acento` y transparente con borde `--color-acento`). |
| `.contenedor-eventos` / `.contenedor-deportes` / `.contenedor-pasos` | `index.html` | Rejillas (`display: grid`) de 3 columnas en escritorio, 2 en tablet y 1 en móvil. |
| `.tarjeta-evento` | `index.html` | Tarjeta con fondo `--fondo-secundario`, borde `--borde-tarjeta` y elevación (`translateY(-8px)`) al pasar el ratón. |
| `.boton-evento` / `.boton-organizadores` | `index.html` | Botones de acción en tarjetas y sección de organizadores con transición a `--color-hover` y `--texto-blanco`. |
| `.tabla-responsive` | `index.html` | Contenedor con `overflow-x: auto` para permitir desplazamiento horizontal en la tabla del calendario en pantallas pequeñas. |
| `.contenedor-principal` | `formulario-inicio-sesion.html`, `formulario-Registro.Deportista.html` | Centra vertical y horizontalmente las cajas de login y registro en pantalla completa. |
| `.campo-form` / `.campo-checkbox` | `formulario-inicio-sesion.html`, `formulario-Registro.Deportista.html` | Estructura y espaciado uniforme para etiquetas e inputs de los formularios de usuario. |
| `.btn-enviar` | `formulario-inicio-sesion.html`, `formulario-Registro.Deportista.html` | Botón de envío de ancho completo (`width: 100%`) con cambio a `--color-hover` y `--texto-blanco` en `:hover`. |
| `.btn-volver` | `formulario-Registro.Deportista.html` | Enlace superior para regresar a la pantalla de inicio de sesión. |

## Diseño adaptable

| Media query | Qué cambia |
| --- | --- |
| `max-width: 1100px` | La cabecera pasa a columna (`flex-direction: column`) con el menú centrado; las rejillas de eventos, deportes, pasos y el pie de página pasan de 3 a 2 columnas. |
| `max-width: 768px` | Las rejillas de eventos, deportes, pasos y el footer pasan a 1 sola columna; la imagen de portada cambia su proporción a `aspect-ratio: 4 / 3`; se reducen márgenes y rellenos laterales. |
| `max-width: 480px` | Se reduce el tamaño de fuente del logo y enlaces; los botones de portada y organizadores pasan a ocupar el 100% del ancho (`flex-direction: column`); se reduce el padding interior de tarjetas y formularios. |

## Cómo modificar los estilos sin romper la web

1. **Editar colores desde `:root`:** Para cambiar la paleta de colores de toda la web, modifica únicamente los valores hexadecimales dentro del bloque `:root` al principio de `rockthesport.css` en lugar de escribir colores sueltos en las reglas individuales.
2. **No eliminar el reset universal:** Mantener `* { box-sizing: border-box; }` al inicio del archivo para que los `padding` y `border` no desborden el ancho de los inputs ni de las columnas `grid`.
3. **Mantener la estructura de rejillas:** En `.contenedor-eventos`, `.contenedor-deportes` y `.contenedor-pasos`, conservar `minmax(0, 1fr)` en `grid-template-columns` para evitar que las imágenes desborden su columna en pantallas medianas.
4. **Respetar el orden de las media queries:** Mantener los puntos de ruptura en orden descendente (`1100px` → `768px` → `480px`) al final del archivo para que las reglas móviles sobrescriban correctamente a las de escritorio.
