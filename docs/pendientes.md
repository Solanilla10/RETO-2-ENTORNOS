# Pendientes, errores conocidos y mejoras

**Tipos:**
- **Pendiente:** falta por hacer.
- **Error conocido:** existe y falla.
- **Mejora:** funciona, pero podría mejorar.

| ID | Tipo | Módulo | Ubicación | Descripción | Prioridad |
|---|---|---|---|---|---|
| P-01 | Pendiente | Programación | `GestorUsuarios` (atributo `usuarios`) | TODO del código: sustituir la lista de usuarios en memoria por persistencia en la base de datos. | Alta |
| P-02 | Pendiente | Programación | `GestorReservas()` (constructor) | TODO del código: cargar el catálogo inicial de pistas desde un fichero de configuración o desde la base de datos. | Media |
| P-03 | Pendiente | Programación | `programacion/src/` | La aplicación Java es el ejemplo del polideportivo: hay que adaptarla a la academia (clases `Alumno`, `Curso`, `Grupo`, `Matricula`) y conectarla con MySQL mediante JDBC. | Alta |
| P-04 | Pendiente | Web | `web/index.html`, secciones `#registro` y `#login` | Los formularios no envían los datos a ninguna parte: conectarlos con la parte Java. | Alta |
| P-05 | Pendiente | BBDD | tabla `alumno` | Añadir columnas `email` (UNIQUE) y `contrasena` para poder registrar e iniciar sesión, como pide el formulario de la web. | Alta |
| P-06 | Pendiente | Web | `web/index.html`, formulario `#registro` | Añadir el campo «Apellido», que es obligatorio (`NOT NULL`) en la tabla `alumno`. | Media |
| E-01 | Error conocido | Web | `web/index.html` (cabecera, `<img src="aekLogo.png">`) | El archivo del logo no está en el repositorio y la imagen no se ve. | Media |
| M-01 | Mejora | Web | `web/estilos.css` | Utilizar variables CSS (`:root { --color-principal: ... }`) para cambiar los colores desde un solo sitio. | Baja |
| M-02 | Mejora | Web | `web/index.html` | Separar las secciones en varias páginas cuando la web crezca. | Baja |
| M-03 | Mejora | BBDD | tabla `seguimiento` | Añadir un índice por `fecha` para acelerar las consultas por día. | Baja |

## Resueltos

| ID anterior | Qué se ha corregido |
| --- | --- |
| P-01, P-02 (antiguos) | `01-esquema.sql` y `02-datos-prueba.sql` ya crean todas las tablas y cargan datos de prueba. |
| E-02 | Los nombres de las columnas del modelo relacional y del diccionario ya coinciden con el script SQL. |
| E-03 | La tabla `matricula` usa `UNIQUE (id_alumno, id_grupo)` en vez de dos `UNIQUE` sueltos. |
