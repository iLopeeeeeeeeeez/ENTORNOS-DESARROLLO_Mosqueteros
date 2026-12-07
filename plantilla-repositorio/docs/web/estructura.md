# Estructura de la web

## Guía rápida

- **Ver la web:** abrir `web/index.html` en el navegador, o usar la extensión Live Server de VS Code manteniendo la estructura de carpetas (`HTML/`, `CSS/`, `IMAGENES/`).
- **Cambiar colores y tipografía:** editar `../CSS/rockthesport.css` (ver [estilos.md](estilos.md)).
- **Añadir una página:** crear el archivo `.html` dentro de la carpeta de vistas, enlazar `../CSS/rockthesport.css` en el `<head>`, reutilizar la estructura de `.cabecera-principal` y `<footer>` y añadir su ruta en el `<nav>`.


## Mapa de navegación

<!-- Lista anidada o diagrama Mermaid. Sustituid el ejemplo. -->

```mermaid
flowchart LR
    index[index.html] --> secciones["Secciones internas (#inicio, #eventos, #calendario, #deportes, #funcionamiento, #organizadores, #inscripcion, #contacto)"]
    index --> login[formulario-inicio-sesion.html]
    login --> registro[formulario-Registro-Deportista.html]
    registro --> login
    login -- "Enviar formulario (POST)" --> index
```

## Páginas

| Archivo | Finalidad | Se llega desde |
| :--- | :--- | :--- |
| `index.html` | Portada principal con hero, tarjetas de eventos destacados, tabla de calendario, catálogo de deportes, pasos de funcionamiento, info para organizadores y formulario de inscripción. | Inicio directo, envío del formulario de login (`action="index.html"`). |
| `formulario-inicio-sesion.html` | Formulario de acceso para usuarios registrados mediante correo electrónico y contraseña. | Botón `Iniciar sesion` en la cabecera de `index.html`, enlace `← Volver` y envío del formulario de `formulario-Registro.Deportista.html`. |
| `formulario-Registro-Deportista.html` | Formulario de alta para nuevos deportistas con validación de contraseña segura y aceptación de términos. | Enlace `Crear una cuenta` en `formulario-inicio-sesion.html`. |

## Bloques comunes

* **Cabecera (`header.cabecera-principal`):** Presente en `index.html`; contiene el logotipo `ROCKTHESPORT` (`<h1>`) y la barra `<nav>` con anclas internas y el botón `Iniciar sesion`.
* **Pie (`footer#contacto`):** Presente en `index.html`; dividido en 3 columnas (`.footer-info`, `.footer-contacto` con email `ikodf@plaiaundi.net` y `.footer-legal` con aviso legal, privacidad y copyright 2026).

## Componentes importantes por página

* **Catálogo de eventos (`#eventos` en `index.html`):** Rejilla de 6 `<article class="tarjeta-evento">` con imagen, categoría, metadatos (fecha, hora, lugar, precio) y botón que redirige al ancla `#inscripcion`.
* **Tabla de calendario (`#calendario` en `index.html`):** Tabla semántica (`<caption>`, `<thead>`, `<tbody>`, `scope="col"`) envuelta en `.tabla-responsive` para permitir scroll horizontal en dispositivos móviles.
* **Formulario de inscripción (`#inscripcion` en `index.html`):** Formulario en la propia portada con selector desplegable (`<select>`) de los 6 eventos disponibles.

## Formularios

| Página | Campo | Tipo HTML | Dato del RETO (tabla.columna o clase) |
| :--- | :--- | :--- | :--- |
| `index.html` (`#formulario-inscripcion`) | `nombre` | `text`, `required` | `deportista.nombre` |
| `index.html` (`#formulario-inscripcion`) | `email` | `email`, `required` | `deportista.email` |
| `index.html` (`#formulario-inscripcion`) | `telefono` | `tel`, `required` | `deportista.telefono` |
| `index.html` (`#formulario-inscripcion`) | `evento` | `select`, `required` | `inscripcion.evento_id` |
| `index.html` (`#formulario-inscripcion`) | `condiciones` | `checkbox`, `required` | Validación frontend (aceptación de condiciones) |
| `formulario-inicio-sesion.html` | `usuario` | `email`, `required` | `deportista.email` |
| `formulario-inicio-sesion.html` | `contrasena` | `password`, `required` | `deportista.contrasena` |
| `formulario-Registro.Deportista.html` | `usuario` | `email`, `required` | `deportista.email` |
| `formulario-Registro.Deportista.html` | `contrasena` | `password`, `pattern`, `required` | `deportista.contrasena` |
| `formulario-Registro.Deportista.html` | `fechanacimiento` | `date`, `required` | `deportista.fecha_nacimiento` |
| `formulario-Registro.Deportista.html` | `nombre` | `text`, `required` | `deportista.nombre` |
| `formulario-Registro.Deportista.html` | `aceptarterminos-y-condiciones` | `checkbox`, `required` | Validación frontend (términos y condiciones) |

## Accesibilidad y validación

| Comprobación | Estado | Observaciones |
| --- | --- | --- |
| `lang` en `<html>` | Sí | Configurado como `lang="es"` en las tres páginas HTML. |
| `alt` en todas las imágenes | Sí | Todas las etiquetas `<img>` de portada, eventos y deportes incluyen texto alternativo descriptivo. |
| `<label>` en todos los campos | Sí | Todos los `<input>` y `<select>` tienen su `<label for="...">` asociado correctamente. |
| Un solo `<h1>` por página | Sí | En `index.html` está en el logo de cabecera; en login y registro está en el título principal de cada formulario. |
| Validador W3C sin errores | Sí | Sin errores en el validador W3C |
| Lighthouse, accesibilidad | 100 | `index.html` |
| Lighthouse, accesibilidad | 100 | `formulario-inicio-sesion.html` |
| Lighthouse, accesibilidad | 100 | `formulario-Registro-Deportista.html` |
