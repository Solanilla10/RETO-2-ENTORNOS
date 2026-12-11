# Trazabilidad de una funcionalidad

<!-- LAB 05: elegid una funcionalidad completa del RETO y usad nombres reales
     que existan en el código, la base de datos y la web. El ejemplo es orientativo. -->

**Funcionalidad:** registro de un nuevo alumno

| Capa | Elemento | Detalle |
| --- | --- | --- |
| Web | `index.html`, sección `#registro` | Formulario "Crear cuenta" con nombre, correo electrónico y contraseña. Todavía no envía ni guarda los datos |
| Java | Pendiente: todavía no hay clase en `programacion/src/` | Tendrá que validar los datos y guardar el alumno en la base de datos |
| BBDD | tabla `Alumno` | Columnas `id_alumno` (PK, AUTO_INCREMENT), `nombre`, `apellido` y `telefono`. No hay columnas para el correo ni la contraseña, y el script `01-esquema.sql` todavía no crea la tabla |

## Recorrido

<La persona abre `index.html`, va a la sección `#registro` y rellena el formulario con su nombre, correo y contraseña. Está previsto que una clase Java valide los datos y guarde el alumno en la tabla `Alumno`; si faltan datos obligatorios, no debería guardarse y se mostraría un error. Actualmente el recorrido no está completo: el formulario no envía los datos, no hay clase Java y la tabla no está creada en el script SQL. Además, el formulario no pide apellido, que es obligatorio en `Alumno`, ni la tabla tiene columnas para el correo y la contraseña.>
