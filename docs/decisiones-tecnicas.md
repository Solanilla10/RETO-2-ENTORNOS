# Decisiones técnicas

## DT-01. Tabla `matricula` entre alumnos y grupos

- **Módulo:** Bases de Datos
- **Fecha:** noviembre de 2026
- **Contexto:** un alumno puede estar en más de un grupo (por ejemplo, un curso normal y uno de conversación) y en cada grupo hay muchos alumnos. Además queríamos guardar cosas de cada matrícula, como las preferencias y las necesidades.
- **Alternativas que vimos:**
  1. Poner `id_grupo` como clave foránea en `alumno`. La descartamos porque así un alumno solo podría estar en un grupo.
  2. Guardar los grupos de cada alumno en una columna de texto. La descartamos porque no se pueden poner claves foráneas y es muy difícil sacar los alumnos de un grupo.
  3. Hacer una tabla intermedia `matricula(id_alumno, id_grupo, preferencias, necesidades)` con `UNIQUE (id_alumno, id_grupo)`.
- **Decisión:** la 3.
- **Consecuencias:** para saber en qué grupos está un alumno hace falta un `JOIN`. Si se borra un alumno se borran sus matrículas (`ON DELETE CASCADE`), pero un grupo con alumnos no se puede borrar (`ON DELETE RESTRICT`).

## DT-02. Separar el Java en tres paquetes: `app`, `modelo` y `servicio`

- **Módulo:** Programación
- **Fecha:** noviembre de 2026
- **Contexto:** la aplicación tiene los menús de consola, los datos (usuarios, pistas y reservas) y unas reglas (máximo 2 reservas al día, horario de 9 a 21). Si está todo junto, para cambiar una regla hay que tocar también el menú.
- **Alternativas que vimos:**
  1. Meter todo en `Main.java`. La descartamos porque queda un archivo enorme, cuesta leerlo y no se puede repartir bien entre nosotros.
  2. Tres paquetes: `com.reto.app` para la consola (`Main`, `Teclado`), `com.reto.modelo` para los datos (`Usuario`, `Pista`, `Reserva`) y `com.reto.servicio` para las reglas (`GestorUsuarios`, `GestorReservas`).
- **Decisión:** la 2. Además usamos el proyecto de ejemplo del polideportivo del LAB 02, que ya venía así, porque nuestra aplicación de la academia todavía no tenía clases suficientes para documentar.
- **Consecuencias:** cuando conectemos con MySQL solo habrá que cambiar los gestores de `servicio` (ver P-01 en [pendientes](pendientes.md)). El menú y el modelo se quedan igual.

## DT-03. La web en una sola página con secciones y un solo CSS

- **Módulo:** Lenguajes de Marcas
- **Fecha:** noviembre de 2026
- **Contexto:** la web tiene cuatro partes (cursos, ayuda, registro e inicio de sesión) y ninguna tiene mucho contenido.
- **Alternativas que vimos:**
  1. Una página por cada parte (`cursos.html`, `registro.html`...). Por ahora la descartamos porque habría que copiar la cabecera, el menú y el pie en cada página y tenerlos siempre iguales a mano.
  2. Una sola página `web/index.html` con secciones (`#cursos`, `#ayuda`, `#registro`, `#login`) a las que se llega desde el menú, y un solo `web/estilos.css`.
- **Decisión:** la 2.
- **Consecuencias:** la cabecera y el menú se cambian en un solo sitio. Si la web crece habrá que separarla en varias páginas (ver M-02 en [pendientes](pendientes.md)).
