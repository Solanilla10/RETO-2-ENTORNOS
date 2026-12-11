# Pendientes, errores conocidos y mejoras

**Tipos:**
- **Pendiente:** falta por hacer.
- **Error conocido:** existe y falla.
- **Mejora:** funciona, pero podría mejorar.

| ID | Tipo | Módulo | Ubicación | Descripción | Prioridad |
|---|---|---|---|---|---|
| P-01 | Pendiente | BBDD | `bbdd/sql/01-esquema.sql` | Completar el esquema de la base de datos con todas las tablas necesarias. | Alta |
| P-02 | Pendiente | BBDD | `bbdd/sql/02-datos-prueba.sql` | Añadir datos de prueba para comprobar el funcionamiento de la base de datos. | Media |
| P-03 | Pendiente | Programación | `programacion/src/` | Completar la parte Java y conectarla con la base de datos. | Alta |
| P-04 | Pendiente | Web | `index.html` | Conectar los formularios de la web con la parte Java. | Alta |
| E-01 | Error conocido | Web | `index.html` | Revisar la referencia al archivo del logo, porque no aparece en el repositorio. | Media |
| E-02 | Error conocido | BBDD | `docs/bbdd/modelo-relacional.md` | Revisar los nombres de algunos campos para que coincidan con el diccionario de datos. | Media |
| E-03 | Error conocido | BBDD | `docs/bbdd/diccionario-datos.md` | Revisar las restricciones UNIQUE de la tabla Matricula. | Alta |
| M-01 | Mejora | Web | `estilos.css` | Utilizar variables CSS para organizar los colores. | Baja |
| M-02 | Mejora | Web | `index.html` | Mejorar la organización de las secciones de la página. | Baja |
| M-03 | Mejora | BBDD | `bbdd/sql/01-esquema.sql` | Añadir índices para mejorar las consultas. | Baja |