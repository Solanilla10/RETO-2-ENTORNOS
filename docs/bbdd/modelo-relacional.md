# Modelo relacional

Las tablas:

CURSO (id_curso PK, precio, codigo, nombre)

GRUPO (id_grupo PK, nivel, cant_alumnos, aula, horario, id_curso Fk, id_profesor FK)

PROFESOR (id_profesor PK, nombre, especialidad, apellido, telefono)

MATRICULA(id_matricula PK, preferencias, necesidades, id_grupo FK, id_alumno FK)

ALUMNO(id_alumno PK, nombre, apellido, telefono)

SEGUIMIENTO(id_seguimiento PK, fecha, nota, asistencia, observaciones, id_alumno FK)


## Relaciones

Grupo-Curso | 1,N | Un grupo pertenece a un solo curso. En un curso pueden pertenecer uno o muchos grupos diferentes.

Profesor-Grupo | 1,N | Un profesor imparte clase a uno o muchos grupos. En un grupo imparte clase un solo profesor.

Alumno-Profesor(Matricula) | N,M | Un profesor le puede dar clase a uno o muchos alumnos diferentes. Un alumno puede tener uno o muchos profesores diferentes.

Seguimiento-Alumno | 1,N | A un alumno se le realiza un unico seguimiento. Muchos alumnos diferentes pueden tener un seguimiento realizado.


## Transformación desde el modelo E-R

En la relacion entre Alumno-Profesor podemos apreciar una cardinalidad N,M. Devido a esto hemos creado una tabla nueva llamada Matricula, la cual sacamos de la relacion se matricula.


## Diagrama (opcional, Mermaid)

    CURSO {
        int id_curso PK
        string codigo UK
        string nombre
        decimal precio
    }


    PROFESOR {
        int id_prof PK
        string nombre
        string apellido
        string especialidad
        string telefono
    }


    ALUMNO {
        int id_alumno PK
        string nombre
        string apellido
        string telefono
    }


    GRUPO {
        int id_grupo PK
        string nivel
        int cant_alum
        string aula
        enum horario
        int id_curso FK
        int id_prof FK
    }


    MATRICULA {
        int id_matricula PK
        int id_alumno FK
        int id_grupo FK
        string preferencia
        string necesidades
    }


    SEGUIMIENTO {
        int id_seguimiento PK
        date fecha
        decimal nota
        boolean asistencia
        string observaciones
        int id_alumno FK
    }