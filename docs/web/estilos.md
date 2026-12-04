# Estilos de la web

## Archivos CSS y orden de carga

1. `Css final.css` (raíz del repositorio): estilos base, cabecera, botones, menú, contenido, tarjetas, preguntas desplegables, formularios, pie de página y diseño adaptable.

Es el único archivo CSS del repositorio. Dentro de él, las media queries van al final para sobrescribir los estilos generales.

## Variables

El CSS no define variables: los colores están escritos directamente en cada regla. Estos son los principales:

| Color | Uso |
| --- | --- |
| `#fff8f0` | Fondo de la página y de los campos de formulario |
| `#2b2118` | Texto general, fondo del pie y botones al pasar el ratón |
| `#a63d00` | Menú, botones de tarjetas y formularios, títulos de tarjetas |
| `#e8590c` | Degradado de la cabecera, borde del pie y campo seleccionado |
| `#f76707` | Final del degradado de la cabecera |
| `#ffffff` | Texto sobre fondos oscuros y fondo de tarjetas |
| `#f1c9a0` | Bordes de tarjetas, desplegables y formularios |
| `#ffe8cc` | Etiquetas, texto del pie y botón principal al pasar el ratón |
| `#4a3b2c` | Texto de tarjetas y desplegables |
| `#6b5a4a` | Texto de introducción |

## Clases reutilizables

| Clase | Dónde se usa | Qué hace |
| --- | --- | --- |
| `.contenedor` | Contenedores | Limita el ancho a 1040px y centra |
| `.cabecera-contenido` | Cabecera | Contiene sus elementos sin desbordamiento |
| `.texto-cabecera` | Cabecera | Coloca el texto junto al logo |
| `.lema` | Cabecera | Da formato al lema |
| `.boton` | Botones y enlaces | Estilo redondeado con borde |
| `.boton.principal` | Botón destacado | Fondo blanco y texto naranja oscuro |
| `.botones` | Grupo de botones | Separa los botones |
| `.menu-lista` | Menú | Menú horizontal; vertical en móvil |
| `.bloque` | Secciones | Separa las secciones |
| `.intro` | Introducciones | Cambia el color y el margen del texto |
| `.rejilla` | Grupo de tarjetas | Elimina el hueco entre elementos en línea |
| `.etiqueta` | Etiquetas | Muestra una etiqueta redondeada |
| `.caja-formulario` | Formularios | Caja centrada de 500px como máximo |
| `.texto-pie-form` | Formularios | Texto pequeño y centrado bajo el formulario |

## Diseño adaptable

| Media query | Qué cambia |
| --- | --- |
| `max-width: 768px` | Cabecera centrada con el logo arriba, textos de cabecera más pequeños y tarjetas en una columna |
| `max-width: 480px` | Menú y botones en columna, logo y títulos más pequeños y márgenes reducidos |

## Cómo modificar los estilos sin romper la web

1. Para cambiar un color, buscar todas sus apariciones y revisar cada una antes de sustituirla.
2. Antes de modificar una clase, comprobar en qué páginas se usa.
3. Si se cambia un estilo general, revisar también las media queries.
4. Probar la web en ordenador, a 768px y a 480px.
5. Si se renombra o mueve el archivo CSS, actualizar los enlaces en el HTML.