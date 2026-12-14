# Decisiones técnicas

## DT-01. Tabla intermedia `matricula` entre alumnos y grupos

- **Módulo:** Bases de Datos
- **Fecha:** 2026-11
- **Contexto:** un alumno puede estar en varios grupos (por ejemplo, un curso intensivo y uno de conversación) y cada grupo tiene muchos alumnos. Además, de cada matrícula queremos guardar datos propios: preferencias y necesidades.
- **Alternativas consideradas:**
  1. Poner una clave foránea `id_grupo` en la tabla `alumno`. Descartada: un alumno solo podría estar en un grupo.
  2. Guardar los grupos de cada alumno en una columna de texto. Descartada: no permite claves foráneas ni consultar los alumnos de un grupo.
  3. Tabla intermedia `matricula(id_alumno, id_grupo, preferencias, necesidades)` con `UNIQUE (id_alumno, id_grupo)`.
- **Decisión:** opción 3.
- **Consecuencias:** hace falta un `JOIN` para saber en qué grupos está un alumno. Al borrar un alumno se borran sus matrículas (`ON DELETE CASCADE`), pero no se puede borrar un grupo que tiene alumnos (`ON DELETE RESTRICT`).

## DT-02. Código Java separado en tres paquetes: `app`, `modelo` y `servicio`

- **Módulo:** Programación
- **Fecha:** 2026-11
- **Contexto:** la aplicación tiene menús de consola, datos (usuarios, pistas, reservas) y reglas (máximo 2 reservas por día, horario de 9 a 21). Si todo está mezclado, cambiar una regla obliga a tocar el menú.
- **Alternativas consideradas:**
  1. Todo el código en `Main.java`. Descartada: un archivo enorme, difícil de leer y de repartir entre el equipo.
  2. Tres paquetes: `com.reto.app` (consola: `Main`, `Teclado`), `com.reto.modelo` (datos: `Usuario`, `Pista`, `Reserva`) y `com.reto.servicio` (reglas: `GestorUsuarios`, `GestorReservas`).
- **Decisión:** opción 2. Usamos el proyecto de ejemplo del polideportivo del LAB 02 porque ya tenía esta estructura y nuestra aplicación de la academia aún no tenía clases suficientes para documentar.
- **Consecuencias:** cuando se conecte con MySQL, solo habrá que cambiar los gestores del paquete `servicio` (ver P-01 en [pendientes](pendientes.md)); el menú y el modelo no cambian.

## DT-03. Web en una sola página con secciones y una sola hoja de estilos

- **Módulo:** Lenguajes de Marcas
- **Fecha:** 2026-11
- **Contexto:** la web tiene cuatro apartados (cursos, ayuda, registro e inicio de sesión) con poco contenido cada uno.
- **Alternativas consideradas:**
  1. Una página HTML por apartado (`cursos.html`, `registro.html`...). Descartada por ahora: habría que repetir la cabecera, el menú y el pie en cada archivo y mantenerlos iguales a mano.
  2. Una sola página `web/index.html` con secciones (`#cursos`, `#ayuda`, `#registro`, `#login`) enlazadas desde el menú, y un único `web/estilos.css`.
- **Decisión:** opción 2.
- **Consecuencias:** la cabecera y el menú solo se cambian en un sitio. Si la web crece, habrá que dividirla en varias páginas (ver M-02 en [pendientes](pendientes.md)).
