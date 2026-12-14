# Modelo relacional

## Tablas

```text
CURSO       (id_curso PK, codigo UNIQUE, nombre, precio)
PROFESOR    (id_profesor PK, nombre, apellido, especialidad, telefono)
ALUMNO      (id_alumno PK, nombre, apellido, telefono)
GRUPO       (id_grupo PK, nivel, cant_alumnos, aula, horario,
             id_curso FK → CURSO.id_curso,
             id_profesor FK → PROFESOR.id_profesor)
MATRICULA   (id_matricula PK, preferencias, necesidades,
             id_alumno FK → ALUMNO.id_alumno,
             id_grupo FK → GRUPO.id_grupo,
             UNIQUE (id_alumno, id_grupo))
SEGUIMIENTO (id_seguimiento PK, fecha, nota, asistencia, observaciones,
             id_alumno FK → ALUMNO.id_alumno)
```

## Relaciones

| Relación | Cardinalidad | Cómo se lee | Qué pasa al borrar |
| --- | --- | --- | --- |
| CURSO – GRUPO | 1:N | Un curso puede tener varios grupos (o ninguno) y cada grupo es de un solo curso. | `ON DELETE RESTRICT`: no deja borrar un curso que tenga grupos. |
| PROFESOR – GRUPO | 1:N | Un profesor da clase a varios grupos (o a ninguno) y cada grupo tiene un solo profesor. | `ON DELETE RESTRICT`: no deja borrar un profesor que tenga grupos. |
| ALUMNO – GRUPO (con MATRICULA) | N:M | Un alumno se puede matricular en uno o varios grupos, y en un grupo puede haber muchos alumnos. | Si se borra un alumno se borran sus matrículas (`CASCADE`). Un grupo con alumnos matriculados no se puede borrar (`RESTRICT`). |
| ALUMNO – SEGUIMIENTO | 1:N | Un alumno puede tener muchos registros de seguimiento y cada registro es de un solo alumno. | `ON DELETE CASCADE`: si se borra el alumno se borra su seguimiento. |

## Paso del modelo E-R al relacional

La relación «se matricula» entre ALUMNO y GRUPO es N:M, así que la convertimos en la tabla `MATRICULA`. Guarda las dos claves foráneas y además las preferencias y necesidades de cada matrícula. Le pusimos `UNIQUE (id_alumno, id_grupo)` para que un alumno no se pueda matricular dos veces en el mismo grupo.

En las relaciones 1:N (CURSO–GRUPO, PROFESOR–GRUPO y ALUMNO–SEGUIMIENTO) la clave foránea va en la tabla del lado N.

## Diagrama E-R

```mermaid
erDiagram
    CURSO ||--o{ GRUPO : "tiene"
    PROFESOR ||--o{ GRUPO : "imparte"
    ALUMNO ||--|{ MATRICULA : "hace"
    GRUPO ||--o{ MATRICULA : "recibe"
    ALUMNO ||--o{ SEGUIMIENTO : "tiene"

    CURSO {
        int id_curso PK
        varchar codigo UK
        varchar nombre
        decimal precio
    }
    PROFESOR {
        int id_profesor PK
        varchar nombre
        varchar apellido
        varchar especialidad
        varchar telefono
    }
    ALUMNO {
        int id_alumno PK
        varchar nombre
        varchar apellido
        varchar telefono
    }
    GRUPO {
        int id_grupo PK
        varchar nivel
        int cant_alumnos
        varchar aula
        enum horario
        int id_curso FK
        int id_profesor FK
    }
    MATRICULA {
        int id_matricula PK
        int id_alumno FK
        int id_grupo FK
        varchar preferencias
        varchar necesidades
    }
    SEGUIMIENTO {
        int id_seguimiento PK
        date fecha
        decimal nota
        boolean asistencia
        varchar observaciones
        int id_alumno FK
    }
```
