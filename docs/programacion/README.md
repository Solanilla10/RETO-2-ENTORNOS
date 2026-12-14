# Documentación de Programación

La parte Java es una aplicación de consola para **reservar pistas de un polideportivo**: registro, inicio de sesión, consulta de pistas, reserva y cancelación. Es el proyecto de ejemplo que se facilitó en el LAB 02 para practicar Javadoc, porque nuestra aplicación de la academia todavía no tenía clases suficientes (ver [decisiones técnicas](../decisiones-tecnicas.md)). Por ahora guarda los datos en memoria y no usa la base de datos.

- Código fuente: [`programacion/src/`](../../programacion/src/)
- Javadoc generado: [`javadoc/index.html`](javadoc/index.html) (descargad el repositorio y abridlo en el navegador)

## Clases principales

| Clase | Paquete | Responsabilidad |
| --- | --- | --- |
| `Main` | `com.reto.app` | Punto de entrada: muestra el menú de consola y llama a los gestores según la opción elegida. |
| `Teclado` | `com.reto.app` | Lee y valida lo que escribe el usuario (enteros dentro de un rango, texto no vacío, fechas `dd/MM/yyyy`). |
| `Usuario` | `com.reto.modelo` | Usuario registrado: nombre y contraseña (mínimo 4 caracteres). |
| `Pista` | `com.reto.modelo` | Pista que se puede reservar: identificador, deporte y precio por hora. |
| `Reserva` | `com.reto.modelo` | Reserva de una pista por un usuario en una fecha y hora (de 9 a 21). |
| `GestorUsuarios` | `com.reto.servicio` | Registro de usuarios (máximo 50), inicio y cierre de sesión. |
| `GestorReservas` | `com.reto.servicio` | Catálogo de pistas, horas libres, crear y cancelar reservas (máximo 2 por usuario y día) y gasto total. |

## Cómo generar el Javadoc

Requisito: JDK 21 o superior (el HTML actual se generó con JDK 25).

1. En Eclipse: *Project → Generate Javadoc…*
2. *Javadoc command*: `<carpeta del JDK>/bin/javadoc` (`javadoc.exe` en Windows), por ejemplo `C:\Program Files\Java\jdk-25\bin\javadoc.exe`.
3. Paquetes: `com.reto.app`, `com.reto.modelo` y `com.reto.servicio`. Visibilidad: *Protected*.
4. *Destination*: `docs/programacion/javadoc`
5. *Extra Javadoc options*: `-encoding UTF-8 -charset UTF-8 -docencoding UTF-8`
6. Abrir `docs/programacion/javadoc/index.html` en el navegador.

Alternativa desde la terminal, en la raíz del repositorio:

```bash
javadoc -d docs/programacion/javadoc -sourcepath programacion/src -subpackages com.reto -encoding UTF-8 -charset UTF-8 -docencoding UTF-8
```

## Tareas pendientes en el código

Los TODO se ven en la vista *Tasks* de Eclipse (*Window → Show View → Tasks*). La lista consolidada y clasificada está en [pendientes.md](../pendientes.md).
