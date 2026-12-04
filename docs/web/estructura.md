# Estructura de la web

<!-- LAB 04: sustituid lo que está entre < > y los ejemplos, y borrad estos comentarios. -->

## Guía rápida

- **Ver la web:** abrir `web/index.html` en el navegador, o usar la extensión Live Server de VS Code.
- **Cambiar colores y tipografía:** variables de `:root` en `<web/css/estilos.css>` (ver [estilos.md](estilos.md)).
- **Añadir una página:** <crearla a partir de ... y añadir su enlace al menú de todas las páginas>.

## Mapa de navegación

<!-- Lista anidada o diagrama Mermaid. Sustituid el ejemplo. -->

```mermaid
flowchart LR
    index[index.html] --> catalogo[catalogo.html]
    index --> contacto[contacto.html]
    catalogo --> detalle[detalle.html]
    detalle --> reserva[reserva.html]
```

## Páginas

| Archivo | Finalidad | Se llega desde |
| --- | --- | --- |
| index.html | <Portada y acceso a las secciones> | <Todas (logo y menú)> |
| <contacto.html> | <Formulario de contacto> | <Menú principal> |

## Bloques comunes

- **Cabecera:** <logo + `nav.menu-principal`>
- **Pie:** <datos de contacto y enlaces legales>

## Componentes importantes por página

<Solo lo que necesita explicación: tablas dinámicas, galerías, formularios complejos…>

## Formularios

| Página | Campo | Tipo HTML | Dato del RETO (tabla.columna o clase) |
| --- | --- | --- | --- |
| <contacto.html> | <email> | <email, required> | <usuario.email> |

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
