# Decisiones técnicas

<!-- LAB 05: tres decisiones, mejor de módulos distintos. Cada una con al menos
     una alternativa real descartada. El ejemplo DT-01 es orientativo: sustituidlo. -->

## DT-01. Tablas intermedias en la base de datos

- **Módulo:** Bases de Datos
- **Fecha:** <2026-12-14>
- **Contexto:** Se considera que las tablas intermedias no son necesarias en la primera versión básica de la base de datos de la empresa, por lo que se ha optado por un modelo más sencillo.
- **Alternativas consideradas:** 
  1. Crear tablas intermedias para representar relaciones N:M.
  2. Mantener las relaciones actuales de uno a muchos (1:N), utilizando claves ajenas.
- **Decisión:** opción 1.
- **Consecuencias:** A medida que surjan nuevas necesidades, se ampliará la base de datos y se relacionarán nuevos elementos sin tener que modificar excesivamente su estructura actual.

## DT-02. Utilizar varias clases en el programa

- **Módulo:** Programación
- **Fecha:** <2026-12-14>
- **Contexto:** Al ser una fase inicial del programa, se ejecuta en una misma clase.
- **Alternativas consideradas:**
  1. Mantener la estructura actual e ir mejorando el programa en la misma clase
  2. Crear clases propias para separar las funcionalidades del programa y mejorar su organización, aunque suponga dedicar más tiempo al desarrollo.
- **Decisión:** opción 2
- **Consecuencias:** El programa dispondrá de una estructura más organizada y será más fácil de mantener y ampliar en el futuro aunque eso requerirá un esfuerzo mayor por parte del equipo.

## DT-03. Utilizar varios archivos CSS

- **Módulo:** Lenguaje de marcas
- **Fecha:** <2026-12-14>
- **Contexto:** Al encontrarse el proyecto en una fase inicial, se ha optado por utilizar un único archivo CSS para gestionar los estilos de toda la página.
- **Alternativas consideradas:**
  1. Mantener un único archivo CSS para centralizar todos los estilos y simplificar el desarrollo inicial.
  2. Crear varios archivos CSS para separar los estilos según las diferentes secciones o páginas.
- **Decisión:** opción 2
- **Consecuencias:** El diseño estará mejor organizado y será más fácil de mantener y ampliar en el futuro, aunque requerirá un mayor esfuerzo inicial para separar y coordinar los diferentes archivos.
