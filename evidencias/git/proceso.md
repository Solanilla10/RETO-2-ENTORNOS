# Proceso de trabajo con Git · LAB 06

Cada parte de la documentación la mejoramos en su propia rama `docs/<tema>`. La subimos a GitHub, abrimos una pull request hacia `main` y la juntamos con un *merge commit*, para que la rama se siga viendo en el historial. El historial entero está en [historial.txt](historial.txt) (`git log --oneline --graph --all`).

## Ramas

| Rama | Quién la hizo | Qué se mejoró | Revisor pedido | En main |
| --- | --- | --- | --- | --- |
| `docs/bbdd` | Kerman Solana (@Solanilla10) | `bbdd/sql/01-esquema.sql`, `bbdd/sql/02-datos-prueba.sql`, `docs/bbdd/*`, `docs/pendientes.md` | Unax Villaseca (@unax776) | Sí · [PR #1](https://github.com/Solanilla10/RETO-2-ENTORNOS/pull/1), commit `c6c69e1` |
| `docs/java` | Kerman Solana (@Solanilla10) | `docs/programacion/README.md`, `docs/decisiones-tecnicas.md`, `@author` de las clases Java, `.gitignore` | Oihan Callao (@polli67) | Sí · [PR #2](https://github.com/Solanilla10/RETO-2-ENTORNOS/pull/2), commit `b86d4f6` |
| `docs/web` | Kerman Solana (@Solanilla10) | `web/index.html` y `web/estilos.css` (antes estaban en la raíz), `docs/web/*`, `README.md`, `docs/trazabilidad.md` | Unax Villaseca (@unax776) | Sí · [PR #3](https://github.com/Solanilla10/RETO-2-ENTORNOS/pull/3), commit `9d4e8cc` |

## Cómo se hizo la revisión

Usamos pull requests en GitHub. En cada una pusimos un revisor y una lista de cosas que comprobar en la descripción (por ejemplo, en la PR #1 crear la base de datos siguiendo solo `docs/bbdd/README.md`).

**Las revisiones no se hicieron antes de juntar las ramas.** Las tres pull requests se juntaron con `main` el 14/12/2026 sin comentarios ni aprobación de los revisores, para no quedarnos sin entregar la documentación. Por lo mismo, todos los commits de este laboratorio son de una sola persona. Queda pendiente que Unax pruebe la guía de la base de datos y rellene la tabla «Probado por» de `docs/bbdd/README.md`.

## Conflictos

No hubo conflictos, porque cada rama tocaba archivos distintos y las tres salían del mismo commit de `main` (`93f5b1b`).
