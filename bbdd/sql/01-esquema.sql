-- =============================================================
-- 01-esquema.sql · Creación de la base de datos y sus tablas
-- Proyecto: RETO · AEK (academia de euskera)
-- SGBD: MySQL 8.0.16 o superior (necesario para que se comprueben los CHECK)
-- Ejecución: mysql -u root -p < bbdd/sql/01-esquema.sql
-- =============================================================
-- El script crea la base de datos `aek` desde cero.
-- ¡Cuidado! Si ya existe, la BORRA y la vuelve a crear.

DROP DATABASE IF EXISTS aek;
CREATE DATABASE aek CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE aek;

-- -------------------------------------------------------------
-- CURSO: cursos que ofrece la academia (A1, A2, B1...)
-- -------------------------------------------------------------
CREATE TABLE curso (
    id_curso  INT           AUTO_INCREMENT PRIMARY KEY,
    codigo    VARCHAR(20)   NOT NULL UNIQUE,
    nombre    VARCHAR(100)  NOT NULL,
    precio    DECIMAL(8,2)  NOT NULL,
    CONSTRAINT chk_curso_precio CHECK (precio >= 0)
);

-- -------------------------------------------------------------
-- PROFESOR: profesorado que imparte los grupos
-- -------------------------------------------------------------
CREATE TABLE profesor (
    id_profesor   INT          AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(50)  NOT NULL,
    apellido      VARCHAR(80)  NOT NULL,
    especialidad  VARCHAR(80),
    telefono      VARCHAR(15)
);

-- -------------------------------------------------------------
-- ALUMNO: personas matriculadas en la academia
-- -------------------------------------------------------------
CREATE TABLE alumno (
    id_alumno  INT          AUTO_INCREMENT PRIMARY KEY,
    nombre     VARCHAR(50)  NOT NULL,
    apellido   VARCHAR(80)  NOT NULL,
    telefono   VARCHAR(15)
);

-- -------------------------------------------------------------
-- GRUPO: cada grupo es una clase concreta de un curso,
-- con un profesor, un aula y un horario
-- -------------------------------------------------------------
CREATE TABLE grupo (
    id_grupo      INT          AUTO_INCREMENT PRIMARY KEY,
    nivel         VARCHAR(30)  NOT NULL,
    cant_alumnos  INT          NOT NULL DEFAULT 0,
    aula          VARCHAR(20)  NOT NULL,
    horario       ENUM('Mañana','Tarde','Noche') NOT NULL,
    id_curso      INT          NOT NULL,
    id_profesor   INT          NOT NULL,
    CONSTRAINT chk_grupo_cant CHECK (cant_alumnos >= 0),
    -- No se puede borrar un curso que todavía tiene grupos
    CONSTRAINT fk_grupo_curso FOREIGN KEY (id_curso)
        REFERENCES curso (id_curso) ON DELETE RESTRICT,
    -- No se puede borrar un profesor que todavía imparte grupos
    CONSTRAINT fk_grupo_profesor FOREIGN KEY (id_profesor)
        REFERENCES profesor (id_profesor) ON DELETE RESTRICT
);

-- -------------------------------------------------------------
-- MATRICULA: tabla intermedia de la relación N:M alumno–grupo
-- -------------------------------------------------------------
CREATE TABLE matricula (
    id_matricula  INT           AUTO_INCREMENT PRIMARY KEY,
    id_alumno     INT           NOT NULL,
    id_grupo      INT           NOT NULL,
    preferencias  VARCHAR(100),
    necesidades   VARCHAR(255),
    -- Un alumno no puede matricularse dos veces en el mismo grupo
    CONSTRAINT uq_matricula_alumno_grupo UNIQUE (id_alumno, id_grupo),
    -- Si se borra un alumno, se borran sus matrículas
    CONSTRAINT fk_matricula_alumno FOREIGN KEY (id_alumno)
        REFERENCES alumno (id_alumno) ON DELETE CASCADE,
    -- No se puede borrar un grupo que tiene alumnos matriculados
    CONSTRAINT fk_matricula_grupo FOREIGN KEY (id_grupo)
        REFERENCES grupo (id_grupo) ON DELETE RESTRICT
);

-- -------------------------------------------------------------
-- SEGUIMIENTO: registro de asistencia y notas de cada alumno
-- -------------------------------------------------------------
CREATE TABLE seguimiento (
    id_seguimiento  INT           AUTO_INCREMENT PRIMARY KEY,
    fecha           DATE          NOT NULL,
    nota            DECIMAL(4,2),
    asistencia      BOOLEAN       NOT NULL DEFAULT TRUE,
    observaciones   VARCHAR(255),
    id_alumno       INT           NOT NULL,
    CONSTRAINT chk_seguimiento_nota CHECK (nota BETWEEN 0 AND 10),
    -- Si se borra un alumno, se borra también su seguimiento
    CONSTRAINT fk_seguimiento_alumno FOREIGN KEY (id_alumno)
        REFERENCES alumno (id_alumno) ON DELETE CASCADE
);
