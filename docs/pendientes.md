# Pendientes, errores conocidos y mejoras

**Tipos:**
- **Pendiente:** falta por hacer.
- **Error conocido:** existe y falla.
- **Mejora:** funciona, pero podría ir mejor.

| ID | Tipo | Módulo | Dónde | Qué pasa | Prioridad |
|---|---|---|---|---|---|
| P-01 | Pendiente | Programación | `GestorUsuarios` (lista `usuarios`) | TODO del código: los usuarios se guardan en una lista en memoria y habría que guardarlos en la base de datos. | Alta |
| P-02 | Pendiente | Programación | Constructor de `GestorReservas` | TODO del código: las pistas están puestas a mano y habría que cargarlas de un fichero o de la base de datos. | Media |
| P-03 | Pendiente | Programación | `programacion/src/` | El Java es el ejemplo del polideportivo. Hay que pasarlo a la academia (clases `Alumno`, `Curso`, `Grupo`, `Matricula`) y conectarlo con MySQL por JDBC. | Alta |
| P-04 | Pendiente | Web | `web/index.html`, secciones `#registro` y `#login` | Los formularios todavía no mandan los datos a ningún sitio. Hay que conectarlos con el Java. | Alta |
| P-05 | Pendiente | BBDD | Tabla `alumno` | Faltan las columnas `email` (UNIQUE) y `contrasena`, que hacen falta para el registro y el login de la web. | Alta |
| P-06 | Pendiente | Web | `web/index.html`, formulario `#registro` | Falta el campo «Apellido», y en la tabla `alumno` es obligatorio (`NOT NULL`). | Media |
| E-01 | Error conocido | Web | `web/index.html` (cabecera, `<img src="aekLogo.png">`) | El logo no está subido al repositorio y no se ve. | Media |
| M-01 | Mejora | Web | `web/estilos.css` | Usar variables CSS (`:root { --color-principal: ... }`) para cambiar los colores desde un solo sitio. | Baja |
| M-02 | Mejora | Web | `web/index.html` | Separar la web en varias páginas si crece. | Baja |
| M-03 | Mejora | BBDD | Tabla `seguimiento` | Poner un índice en `fecha` para que las búsquedas por día vayan más rápido. | Baja |

## Ya resueltos

| ID antiguo | Qué hicimos |
| --- | --- |
| P-01 y P-02 (los de antes) | `01-esquema.sql` y `02-datos-prueba.sql` ya crean todas las tablas y meten datos de prueba. |
| E-02 | Los nombres de las columnas del modelo relacional y del diccionario ya son los mismos que en el SQL. |
| E-03 | En `matricula` pusimos `UNIQUE (id_alumno, id_grupo)` en vez de dos `UNIQUE` por separado. |
