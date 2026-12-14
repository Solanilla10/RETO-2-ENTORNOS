# RETO · AEK

## Descripción del proyecto

AEK es una academia de euskera que lleva a mano los cursos, los grupos, los profesores, las matrículas y las notas de los alumnos. Con este proyecto queremos que tenga todo eso organizado en un programa, y que los alumnos puedan ver los cursos y registrarse desde la web.

El proyecto tiene tres partes: la base de datos en MySQL, la web en HTML y CSS, y una aplicación Java de consola.

> **Ojo con la parte de Java:** para el LAB 02 (Javadoc) usamos el proyecto de ejemplo del polideportivo que nos pasaron en clase, porque nuestra aplicación todavía no tenía clases suficientes. Por eso las clases son `Usuario`, `Pista` y `Reserva`. Pasarla a la academia lo tenemos apuntado como pendiente (P-03 en [pendientes](docs/pendientes.md)).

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

### Qué hay que tener instalado

| Programa | Versión | Para qué |
| --- | --- | --- |
| JDK | 21 o más nuevo (el Javadoc lo generamos con el 25) | Compilar y ejecutar el Java y generar el Javadoc. |
| Eclipse | 2024-03 o más nuevo | Abrir el proyecto Java. También se puede compilar con `javac` sin Eclipse. |
| MySQL Server y MySQL Workbench | 8.0.16 o más nuevo | Crear la base de datos `aek`. Con versiones más viejas no se comprueban los `CHECK`. |
| MySQL Connector/J (JDBC) | 8.x | De momento no hace falta. Lo necesitaremos cuando conectemos Java con MySQL (P-01 en [pendientes](docs/pendientes.md)). |
| Navegador | Chrome, Firefox o Edge | Ver la web. |

### En qué orden ponerlo en marcha

1. **Base de datos:** se crea con los scripts de `bbdd/sql/`. Los pasos están en la [guía de la base de datos](docs/bbdd/README.md).
2. **Aplicación Java:** en Eclipse, *File → New → Java Project*, quitar *Use default location*, elegir la carpeta `programacion/` y ejecutar `com.reto.app.Main`. Desde la terminal sería así:

   ```bash
   javac -d out $(find programacion/src -name "*.java")
   java -cp out com.reto.app.Main
   ```

3. **Web:** abrir `web/index.html` en el navegador, o con Live Server en VS Code.

### Qué depende de qué

- Ahora mismo cada parte funciona por su cuenta: el Java guarda los datos en memoria y los formularios de la web no envían nada.
- Cuando las conectemos, el Java va a necesitar la base de datos `aek` creada y el conector JDBC, y la web le mandará los datos al Java.
- `web/index.html` tiene que estar en la misma carpeta que `web/estilos.css`, si no la web sale sin estilos.
