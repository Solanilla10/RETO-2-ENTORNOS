# Estructura de la web

<!-- LAB 04: sustituid lo que está entre < > y los ejemplos, y borrad estos comentarios. -->

## Guía rápida

- **Ver la web:** abrir `web/index.html` en el navegador, o usar la extensión Live Server de VS Code.
- **Cambiar colores y tipografía:** variables de `:root` en `<web/css/estilos.css>` (ver [estilos.md](estilos.md)).
- **Añadir una página:** <crearla a partir de ... y añadir su enlace al menú de todas las páginas>.

## Mapa de navegación

<!-- Lista anidada o diagrama Mermaid. Sustituid el ejemplo. -->

Solo tenemos un index llamado index.hatml. En un futuro cambiaremos y crearemos varios index para cada cosa.

## Páginas

Todavia no lo tenemos

## Bloques comunes

- **Cabecera:** <'imagen del logo'-> Nombre de la empresa -> Descripción -> Botón para ver cursos -> boton para registro>
  
- **Barra de navegación** <'Lista de los botones -> Botón de cursos -> Botón de ayuda -> Botón de registro -> Botón de de login>
  
- **Main** <'Sección de cursos (A1, A2, B1, B2, C1 Y C2) -> Sección de ayuda (Toda la información de como apuntarse a los cursos) ->Sección de registro -> sección de inicio de sesión>

- **Pie:** <'Los derechos -> como contactar con AEK>

## Componentes importantes por página

<Solo lo que necesita explicación: tablas dinámicas, galerías, formularios complejos…>

## Formularios

Formulario de registro -> nombre, correo y contraseña necesarios en este formulario.

Formulario de inicio de sesión -> El correo que has usado en el registro y la contraseña que has puesto asociada al correo ( ambos necesarios)


## Accesibilidad y validación

| Comprobación | Estado | Observaciones |
| --- | --- | --- |
| `lang` en `<html>` | <Sí / No> | |
| `alt` en todas las imágenes | <Sí / No> | |
| `<label>` en todos los campos | <Sí / No> | |
| Un solo `<h1>` por página | <Sí / No> | |
| Validador W3C sin errores | <Sí / No> | <Errores pendientes → pendientes.md> |
| Lighthouse, accesibilidad | <0-100> | <Página analizada> |
