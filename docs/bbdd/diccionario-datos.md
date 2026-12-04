# Diccionario de datos

<!-- LAB 03: una sección por cada tabla de la base de datos, con TODAS sus
     columnas. El ejemplo es genérico: sustituidlo por vuestras tablas. -->

## Tabla `CURSO`

Guarda los cursos registradas en la aplicación.

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_curso | INT | Si | PK | AUTO_INCREMENT | Identificador único |
| codigo | VARCHAR(20) | No | |UNIQUE| Codigo; no puede repetirse |
| nombre | VARCHAR(100) | No | |  | Nombre completo |
| precio | DECIMAL(8,2) | No | | CHECK (precio >= 0) |  Precio del curso  |

## Tabla `Profesor`

<Qué guarda esta tabla.>

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_prof | INT | No | PK | AUTO_INCREMENT | Identificador único |
| nombre | VARCHAR(50) | No | | | Nombre |
| apellido | VARCHAR(80) | No |  |  | Apellido |
| especialidad | VARCHAR(80) | Si |  |  | Especialidad |
| telefono | VARCHAR(15) | Si |  |  | Telefono |

## Tabla `Alumno`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_alumno | INT | Si | PK | AUTO_INCREMENT | Identificador único |
| nombre | VARCHAR(50) | No | | | Nombre |
| apellido | VARCHAR(80) | No | | | Apellido |
| telefono | VARCHAR(15) | Si | | | Telefono |

## Tabla `Grupo`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_grupo | INT | Si | PK | AUTO_INCREMENT | Identificador único |
| nivel | VARCHAR(30) | No | | | |
| cant_alum | INT | No | | DEFAULT 0 CHECK (cant_alum >= 0) | Cantidad |
| aula | VARCHAR(20) | No | | | Aula |
| horario | ENUM('Mañana','Tarde','Noche') | No |  |  | Horario |
| id_curso | INT | No | FK | | Identificador |
| id_prof | INT | No | FK | | Identificador |

## Tabla `Matricula`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_matricula | INT | Si | PK | AUTO_INCREMENT | Identificador único |
| id_alumno | INT | No | FK | UNIQUE | Identificador |
| id_grupo | INT | No | FK | UNIQUE | Identificador |
| preferencia | VARCHAR(100) | Si | | | Preferencia |
| necesidades | VARCHAR(255) | Si | | | Necesidades |

## Tabla `Seguimiento`

| Columna | Tipo | Nulo | Clave | Restricciones | Descripción |
| --- | --- | --- | --- | --- | --- |
| id_seguimiento | INT | Si | PK | AUTO_INCREMENT | Identificador único |
| fecha | DATE | No | | | Fecha |
| nota | DECIMAL(4,2) | Si | | CHECK (nota BETWEEN 0 AND 10) | Nota |
| asistencia | BOOLEAN | No | | DEFAULT TRUE | Asistencia |
| observaciones | VARCHAR(255) | Si | | | Observaciones |
| id_alumno | INT | No | FK | | Identificador |