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

| Relación | Cardinalidad | Lectura en los dos sentidos | Al borrar |
| --- | --- | --- | --- |
| CURSO – GRUPO | 1:N | Un curso tiene 0 o muchos grupos; cada grupo pertenece a un solo curso. | `ON DELETE RESTRICT`: no se puede borrar un curso que tiene grupos. |
| PROFESOR – GRUPO | 1:N | Un profesor imparte 0 o muchos grupos; cada grupo lo imparte un solo profesor. | `ON DELETE RESTRICT`: no se puede borrar un profesor que imparte grupos. |
| ALUMNO – GRUPO (a través de MATRICULA) | N:M | Un alumno se matricula en 1 o muchos grupos; en un grupo hay 0 o muchos alumnos. | Al borrar un alumno se borran sus matrículas (`CASCADE`); no se puede borrar un grupo con matrículas (`RESTRICT`). |
| ALUMNO – SEGUIMIENTO | 1:N | Un alumno tiene 0 o muchos registros de seguimiento; cada registro es de un solo alumno. | `ON DELETE CASCADE`: al borrar un alumno se borra su seguimiento. |

## Transformación desde el modelo E-R

La relación «se matricula» entre ALUMNO y GRUPO es N:M, así que se convierte en la tabla intermedia `MATRICULA`, que guarda las dos claves foráneas y los datos propios de la matrícula (preferencias y necesidades). La restricción `UNIQUE (id_alumno, id_grupo)` impide que el mismo alumno se matricule dos veces en el mismo grupo.

Las relaciones 1:N (CURSO–GRUPO, PROFESOR–GRUPO y ALUMNO–SEGUIMIENTO) se resuelven poniendo la clave foránea en la tabla del lado N.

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
