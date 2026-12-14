# Proceso de trabajo con Git · LAB 06

Cada parte de la documentación se mejoró en su propia rama `docs/<tema>`, se subió a GitHub, se abrió una pull request hacia `main` y se integró con un *merge commit* para que la rama siga viéndose en el historial. El historial completo está en [historial.txt](historial.txt) (`git log --oneline --graph --all`).

## Ramas

| Rama | Autor/a | Documentos mejorados | Revisor/a pedido | Integrada en main |
| --- | --- | --- | --- | --- |
| `docs/bbdd` | Kerman Solana (@Solanilla10) | `bbdd/sql/01-esquema.sql`, `bbdd/sql/02-datos-prueba.sql`, `docs/bbdd/*`, `docs/pendientes.md` | Unax Villaseca (@unax776) | Sí · [PR #1](https://github.com/Solanilla10/RETO-2-ENTORNOS/pull/1), commit `c6c69e1` |
| `docs/java` | Kerman Solana (@Solanilla10) | `docs/programacion/README.md`, `docs/decisiones-tecnicas.md`, `@author` de las clases Java, `.gitignore` | Oihan Callao (@polli67) | Sí · [PR #2](https://github.com/Solanilla10/RETO-2-ENTORNOS/pull/2), commit `b86d4f6` |
| `docs/web` | Kerman Solana (@Solanilla10) | `web/index.html` y `web/estilos.css` (movidos desde la raíz), `docs/web/*`, `README.md`, `docs/trazabilidad.md` | Unax Villaseca (@unax776) | Sí · [PR #3](https://github.com/Solanilla10/RETO-2-ENTORNOS/pull/3), commit `9d4e8cc` |

## Cómo se ha hecho la revisión

Se usaron pull requests en GitHub, con revisor asignado en cada una y una lista de comprobaciones en la descripción (por ejemplo, en la PR #1 reconstruir la base de datos siguiendo solo `docs/bbdd/README.md`).

**Las revisiones no llegaron a hacerse antes de integrar:** las tres pull requests se fusionaron en `main` el 14/12/2026 sin comentarios ni aprobación de los revisores, para no dejar la documentación sin entregar. Por el mismo motivo, todos los commits de este laboratorio son de un solo integrante. Queda pendiente que Unax pruebe la guía de reconstrucción y rellene la tabla «Probado por» de `docs/bbdd/README.md`.

## Conflictos

No hubo conflictos: cada rama modificaba archivos distintos y las tres partían del mismo commit de `main` (`93f5b1b`).
