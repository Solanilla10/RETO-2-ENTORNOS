# Documentación de Programación

La parte de Java es una aplicación de consola para **reservar pistas en un polideportivo**: te registras, inicias sesión, ves las pistas, reservas y cancelas. Es el proyecto de ejemplo que nos dieron en el LAB 02 para practicar el Javadoc, porque nuestra aplicación de la academia todavía no tenía clases suficientes (está explicado en las [decisiones técnicas](../decisiones-tecnicas.md)). De momento guarda los datos en memoria y no usa la base de datos.

- Código: [`programacion/src/`](../../programacion/src/)
- Javadoc generado: [`javadoc/index.html`](javadoc/index.html) (hay que descargar el repositorio y abrirlo en el navegador)

## Clases principales

| Clase | Paquete | Para qué sirve |
| --- | --- | --- |
| `Main` | `com.reto.app` | Arranca el programa, enseña el menú y según la opción llama a los gestores. |
| `Teclado` | `com.reto.app` | Lee lo que escribe el usuario y lo comprueba (números dentro de un rango, texto no vacío, fechas `dd/MM/yyyy`). |
| `Usuario` | `com.reto.modelo` | Un usuario registrado: nombre y contraseña (mínimo 4 caracteres). |
| `Pista` | `com.reto.modelo` | Una pista que se puede reservar: id, deporte y precio por hora. |
| `Reserva` | `com.reto.modelo` | La reserva de una pista por un usuario en un día y una hora (de 9 a 21). |
| `GestorUsuarios` | `com.reto.servicio` | Registra usuarios (máximo 50) y lleva el inicio y cierre de sesión. |
| `GestorReservas` | `com.reto.servicio` | Tiene las pistas, mira las horas libres, crea y cancela reservas (máximo 2 por usuario y día) y calcula lo que lleva gastado cada usuario. |

## Cómo generar el Javadoc

Hace falta el JDK 21 o más nuevo (el HTML que hay subido está hecho con el JDK 25).

1. En Eclipse: *Project → Generate Javadoc…*
2. En *Javadoc command* poner `<carpeta del JDK>/bin/javadoc` (en Windows es `javadoc.exe`), por ejemplo `C:\Program Files\Java\jdk-25\bin\javadoc.exe`.
3. Marcar los paquetes `com.reto.app`, `com.reto.modelo` y `com.reto.servicio`, con visibilidad *Protected*.
4. En *Destination* poner `docs/programacion/javadoc`.
5. En *Extra Javadoc options* poner `-encoding UTF-8 -charset UTF-8 -docencoding UTF-8` para que salgan bien las tildes.
6. Abrir `docs/programacion/javadoc/index.html` en el navegador.

También se puede hacer desde la terminal, en la carpeta principal del repositorio:

```bash
javadoc -d docs/programacion/javadoc -sourcepath programacion/src -subpackages com.reto -encoding UTF-8 -charset UTF-8 -docencoding UTF-8
```

## Tareas pendientes en el código

Los TODO se ven en Eclipse en la vista *Tasks* (*Window → Show View → Tasks*). La lista completa y ordenada está en [pendientes.md](../pendientes.md).
