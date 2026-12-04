# Estructura de la web

## Guía rápida

- **Ver la web:** abrir `index.html` (raíz del repositorio) en el navegador, o usar la extensión Live Server de VS Code.
- **Cambiar colores y tipografía:** editar `estilos.css`. Para el color principal, buscar `#a63d00` y revisar sus apariciones; para la tipografía, cambiar `font-family` (ver [estilos.md](estilos.md)).
- **Añadir una página:** crearla a partir de `index.html` y añadir su enlace al menú. Los enlaces a secciones deben ser como `index.html#cursos`.

## Mapa de navegación

```mermaid
flowchart LR
    index[index.html] --> cursos["#cursos"]
    index --> ayuda["#ayuda"]
    index --> registro["#registro"]
    index --> login["#login"]
    cursos --> login
    registro --> login
    login --> registro
```

## Páginas

| Archivo | Finalidad | Se llega desde |
| --- | --- | --- |
| `index.html` | Presentar AEK, sus cursos, la ayuda, el registro y el inicio de sesión | Es la página de entrada |

## Bloques comunes

- **Cabecera:** logo, nombre, lema y botones "Ver cursos" y "Registrarse".
- **Menú:** Cursos, Ayuda, Registrarse e Iniciar sesión.
- **Pie:** derechos reservados, correo y teléfono de contacto.

## Componentes importantes por página

- **Catálogo:** seis cursos, de A1 a C2, con botón "Apuntarme".
- **Preguntas frecuentes:** tres desplegables.
- **Formularios:** registro e inicio de sesión; todavía no guardan datos.

## Formularios

| Página | Campo | Tipo HTML | Dato del RETO (tabla.columna o clase) |
| --- | --- | --- | --- |
| index.html (registro) | Nombre | text | Alumno.nombre |
| index.html (registro) | Correo electrónico | email | Pendiente: no existe columna en la BD |
| index.html (registro) | Contraseña | password | Pendiente: no existe columna en la BD |
| index.html (login) | Correo electrónico | email | Pendiente: no existe columna en la BD |
| index.html (login) | Contraseña | password | Pendiente: no existe columna en la BD |

## Accesibilidad y validación

- El idioma de la página está definido mediante `lang="es"`.
- La imagen del logo tiene texto alternativo (alt).
- Todos los campos de los formularios tienen etiquetas (label).
- La página contiene un único h1.
- Se ha mejorado el contraste de los enlaces de los formularios.
- Se ha comprobado el diseño adaptable en una pantalla de 400 x 845 píxeles.
- Los enlaces internos tienen sus secciones correspondientes.

### Validador W3C

- Resultado inicial: 1 error y 0 avisos.
- Error: espacio en el nombre del archivo CSS.
- Solución: cambiar el nombre a estilos.css y actualizar el HTML.
- Resultado final: 0 errores y 0 avisos.

### Lighthouse

- Puntuación inicial de accesibilidad: 94/100.
- Problema: contraste insuficiente en los enlaces de los formularios.
- Solución: utilizar un color naranja más oscuro.
- Puntuación final de accesibilidad: 100/100.

### Aspectos pendientes

- Solucionar la visualización del logo de AEK.
- Completar las comprobaciones manuales de accesibilidad y navegación.
