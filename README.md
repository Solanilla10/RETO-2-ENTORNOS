# RETO · AEK

## Descripción del proyecto

AEK es una academia de euskera que hoy gestiona a mano sus cursos, grupos, profesorado, matrículas y el seguimiento de su alumnado. Este proyecto le da una solución informática para organizar esa información y permitir que el alumnado consulte los cursos y se registre por internet.

Tiene tres partes: una **base de datos MySQL** con los datos de la academia, una **web en HTML y CSS** con los cursos y los formularios de registro e inicio de sesión, y una **aplicación Java** de consola.

> **Nota sobre la parte Java:** para documentar con Javadoc (LAB 02) se ha usado el proyecto de ejemplo del polideportivo que se facilitó en clase, porque la aplicación de la academia todavía no tenía clases suficientes. Por eso sus clases son `Usuario`, `Pista` y `Reserva`. Adaptarla a la academia es un pendiente (P-03 en [pendientes](docs/pendientes.md)).

## Equipo

| Integrante | Usuario Git | Responsabilidad principal |
| --- | --- | --- |
| Unax Villaseca | @unax776 | Programación |
| Kerman Solana | @Solanilla10 | Base de datos |
| Oihan Callao | @polli67 | Desarrollo web |

## Índice de la documentación

- [Programación (Java)](docs/programacion/README.md)
- [Base de datos](docs/bbdd/README.md)
- [Web (HTML y CSS)](docs/web/README.md)
- [Decisiones técnicas](docs/decisiones-tecnicas.md)
- [Pendientes, errores conocidos y mejoras](docs/pendientes.md)
- [Trazabilidad entre módulos](docs/trazabilidad.md)
- [Evidencias de Git](evidencias/git/proceso.md)

## Estructura del repositorio

| Carpeta | Contenido |
| --- | --- |
| `programacion/` | Código fuente de la aplicación Java. |
| `bbdd/sql/` | Scripts de creación y gestión de la base de datos. |
| `web/` | Páginas HTML y hojas de estilos CSS. |
| `docs/` | Documentación técnica de los diferentes módulos. |
| `evidencias/` | Evidencias del trabajo colaborativo, revisiones y auditorías. |

## Cómo empezar

### Requisitos

| Herramienta | Versión | Para qué |
| --- | --- | --- |
| JDK | 21 o superior (el Javadoc se generó con JDK 25) | Compilar y ejecutar la aplicación Java y generar el Javadoc. |
| Eclipse IDE | 2024-03 o superior | Abrir el proyecto Java (opcional: también se puede compilar con `javac`). |
| MySQL Server + MySQL Workbench | 8.0.16 o superior | Crear la base de datos `aek` (desde la 8.0.16 se comprueban las restricciones `CHECK`). |
| Conector JDBC (MySQL Connector/J) | 8.x | Todavía no se usa: hará falta cuando Java se conecte a MySQL (P-01 en [pendientes](docs/pendientes.md)). |
| Navegador web | Chrome, Firefox o Edge actualizados | Ver la web. |

### Orden de puesta en marcha

1. **Base de datos:** crearla con los scripts de `bbdd/sql/` siguiendo la [guía de reconstrucción](docs/bbdd/README.md).
2. **Aplicación Java:** en Eclipse, *File → New → Java Project*, desmarcar *Use default location* y elegir la carpeta `programacion/`; ejecutar `com.reto.app.Main`. Desde la terminal:

   ```bash
   javac -d out $(find programacion/src -name "*.java")
   java -cp out com.reto.app.Main
   ```

3. **Web:** abrir `web/index.html` en el navegador o con la extensión *Live Server* de VS Code.

### Dependencias entre partes

- Hoy las tres partes funcionan **por separado**: la aplicación Java guarda los datos en memoria y la web no envía los formularios.
- Cuando estén conectadas, la aplicación Java necesitará la base de datos `aek` creada y el conector JDBC, y los formularios de la web enviarán los datos a Java.
- `web/index.html` necesita `web/estilos.css` en la misma carpeta para verse con su diseño.
