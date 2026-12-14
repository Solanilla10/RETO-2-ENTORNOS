# Trazabilidad de una funcionalidad

**Funcionalidad:** registrar un alumno nuevo

| Capa | Elemento | Detalle |
| --- | --- | --- |
| Web | `web/index.html`, sección `#registro` | Formulario «Crear cuenta» con nombre, correo y contraseña. De momento no envía ni guarda nada. |
| Java | `GestorUsuarios.registrarUsuario(String nombre, String contrasena)` | Devuelve `false` si el nombre ya existe o si ya hay 50 usuarios. Si el nombre está vacío o la contraseña tiene menos de 4 caracteres lanza `IllegalArgumentException`. Si todo va bien devuelve `true`. Ahora guarda los usuarios en una lista en memoria (es el ejemplo del polideportivo). |
| BBDD | Tabla `alumno` | Columnas `id_alumno` (PK, AUTO_INCREMENT), `nombre` (NOT NULL), `apellido` (NOT NULL) y `telefono`. No tiene columnas para el correo ni la contraseña. |

## Recorrido

El alumno abre `web/index.html`, va a la sección `#registro` y pone su nombre, su correo y una contraseña. La idea es que el formulario mande esos datos a `GestorUsuarios.registrarUsuario`, que comprueba que el nombre no esté repetido y que la contraseña valga, y que luego se guarde una fila en la tabla `alumno`. Si el nombre ya existe el método devuelve `false`, y si los datos no valen lanza una excepción. En los dos casos habría que enseñar un error en la web.

Ahora mismo esto no funciona entero: el formulario no envía los datos (P-04), `GestorUsuarios` guarda en memoria y no en MySQL (P-01), la tabla `alumno` no tiene `email` ni `contrasena` (P-05) y el formulario no pide el apellido, que es obligatorio (P-06). Está todo apuntado en [pendientes](pendientes.md).
