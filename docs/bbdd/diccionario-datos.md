# Diccionario de datos

Base de datos `aek`. Los nombres coinciden con [`bbdd/sql/01-esquema.sql`](../../bbdd/sql/01-esquema.sql).

## Tabla `curso`

Guarda los cursos que ofrece la academia (niveles A1 a C2).

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_curso | INT | No | PK | AUTO_INCREMENT | Identificador único del curso |
| codigo | VARCHAR(20) | No | | UNIQUE | Código del curso (A1, B2...); no puede repetirse para no confundir dos cursos |
| nombre | VARCHAR(100) | No | | | Nombre completo del curso |
| precio | DECIMAL(8,2) | No | | CHECK (precio >= 0) | Precio del curso en euros; no puede ser negativo |

## Tabla `profesor`

Guarda el profesorado de la academia que imparte los grupos.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_profesor | INT | No | PK | AUTO_INCREMENT | Identificador único del profesor |
| nombre | VARCHAR(50) | No | | | Nombre |
| apellido | VARCHAR(80) | No | | | Apellido |
| especialidad | VARCHAR(80) | Sí | | | Área en la que está especializado (gramática, conversación...) |
| telefono | VARCHAR(15) | Sí | | | Teléfono de contacto |

## Tabla `alumno`

Guarda las personas que se matriculan en la academia.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_alumno | INT | No | PK | AUTO_INCREMENT | Identificador único del alumno |
| nombre | VARCHAR(50) | No | | | Nombre |
| apellido | VARCHAR(80) | No | | | Apellido |
| telefono | VARCHAR(15) | Sí | | | Teléfono de contacto |

## Tabla `grupo`

Cada grupo es una clase concreta de un curso, con un profesor, un aula y un horario.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_grupo | INT | No | PK | AUTO_INCREMENT | Identificador único del grupo |
| nivel | VARCHAR(30) | No | | | Nivel del grupo |
| cant_alumnos | INT | No | | DEFAULT 0, CHECK (cant_alumnos >= 0) | Número de alumnos del grupo |
| aula | VARCHAR(20) | No | | | Aula donde se da la clase |
| horario | ENUM('Mañana','Tarde','Noche') | No | | | Franja horaria del grupo |
| id_curso | INT | No | FK → curso.id_curso | ON DELETE RESTRICT | Curso al que pertenece el grupo |
| id_profesor | INT | No | FK → profesor.id_profesor | ON DELETE RESTRICT | Profesor que imparte el grupo |

## Tabla `matricula`

Tabla intermedia de la relación N:M entre alumno y grupo: cada fila es la matrícula de un alumno en un grupo.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_matricula | INT | No | PK | AUTO_INCREMENT | Identificador único de la matrícula |
| id_alumno | INT | No | FK → alumno.id_alumno | ON DELETE CASCADE; UNIQUE junto con id_grupo | Alumno matriculado |
| id_grupo | INT | No | FK → grupo.id_grupo | ON DELETE RESTRICT; UNIQUE junto con id_alumno | Grupo en el que se matricula |
| preferencias | VARCHAR(100) | Sí | | | Preferencias del alumno (horario, tamaño del grupo...) |
| necesidades | VARCHAR(255) | Sí | | | Necesidades especiales a tener en cuenta |

`UNIQUE (id_alumno, id_grupo)`: un alumno no puede matricularse dos veces en el mismo grupo, pero sí en grupos distintos.

## Tabla `seguimiento`

Registro de asistencia, notas y observaciones de cada alumno.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_seguimiento | INT | No | PK | AUTO_INCREMENT | Identificador único del registro |
| fecha | DATE | No | | | Día al que corresponde el registro |
| nota | DECIMAL(4,2) | Sí | | CHECK (nota BETWEEN 0 AND 10) | Nota obtenida; vacía si ese día no hubo evaluación |
| asistencia | BOOLEAN | No | | DEFAULT TRUE | Si el alumno asistió a clase |
| observaciones | VARCHAR(255) | Sí | | | Comentarios del profesor |
| id_alumno | INT | No | FK → alumno.id_alumno | ON DELETE CASCADE | Alumno al que corresponde el registro |
