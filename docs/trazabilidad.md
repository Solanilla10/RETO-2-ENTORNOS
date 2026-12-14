# Trazabilidad de una funcionalidad

**Funcionalidad:** registro de un nuevo alumno

| Capa | Elemento | Detalle |
| --- | --- | --- |
| Web | `web/index.html`, sección `#registro` | Formulario «Crear cuenta» con nombre, correo electrónico y contraseña. Todavía no envía ni guarda los datos. |
| Java | `GestorUsuarios.registrarUsuario(String nombre, String contrasena)` | Devuelve `false` si el nombre ya existe o se ha llegado al máximo de 50 usuarios, y lanza `IllegalArgumentException` si el nombre está vacío o la contraseña tiene menos de 4 caracteres. Devuelve `true` si registra al usuario. Hoy guarda los datos en una lista en memoria (proyecto de ejemplo del polideportivo). |
| BBDD | tabla `alumno` | Columnas `id_alumno` (PK, AUTO_INCREMENT), `nombre` (NOT NULL), `apellido` (NOT NULL) y `telefono`. No hay columnas para el correo ni la contraseña. |

## Recorrido

La persona abre `web/index.html`, va a la sección `#registro` y rellena su nombre, correo y contraseña. Está previsto que el formulario envíe los datos a `GestorUsuarios.registrarUsuario`, que valida que el nombre no esté repetido y que la contraseña sea válida, y que después se inserte una fila en la tabla `alumno`; si el nombre ya existe el método devuelve `false`, y si los datos no son válidos lanza una excepción, y en ambos casos se mostraría un error.

Hoy el recorrido está incompleto: el formulario no envía los datos (P-04), `GestorUsuarios` guarda en memoria y no en MySQL (P-01), la tabla `alumno` no tiene `email` ni `contrasena` (P-05) y el formulario no pide el apellido, que es obligatorio (P-06). Ver [pendientes](pendientes.md).
