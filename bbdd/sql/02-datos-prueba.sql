-- =============================================================
-- 02-datos-prueba.sql · Datos de prueba
-- Ejecutar DESPUÉS de 01-esquema.sql
-- Ejecución: mysql -u root -p aek < bbdd/sql/02-datos-prueba.sql
-- =============================================================
-- Datos inventados: no hay datos personales ni contraseñas reales.

USE aek;

INSERT INTO curso (codigo, nombre, precio) VALUES
    ('A1', 'Euskera A1 · Iniciación',  180.00),
    ('A2', 'Euskera A2 · Básico',      180.00),
    ('B1', 'Euskera B1 · Intermedio',  220.00),
    ('B2', 'Euskera B2 · Intermedio alto', 220.00),
    ('C1', 'Euskera C1 · Avanzado',    260.00),
    ('C2', 'Euskera C2 · Superior',    260.00);

INSERT INTO profesor (nombre, apellido, especialidad, telefono) VALUES
    ('Miren', 'Etxeberria', 'Gramática',   '600000001'),
    ('Jon',   'Agirre',     'Conversación', '600000002');

INSERT INTO alumno (nombre, apellido, telefono) VALUES
    ('Ane',   'Garcia',   '611000001'),
    ('Mikel', 'Lopez',    '611000002'),
    ('Leire', 'Martinez', NULL);

INSERT INTO grupo (nivel, cant_alumnos, aula, horario, id_curso, id_profesor) VALUES
    ('A1', 2, 'Aula 1', 'Tarde',  1, 1),
    ('B1', 1, 'Aula 2', 'Mañana', 3, 2);

INSERT INTO matricula (id_alumno, id_grupo, preferencias, necesidades) VALUES
    (1, 1, 'Clases por la tarde', NULL),
    (2, 1, NULL, 'Material en letra grande'),
    (3, 2, 'Grupo reducido', NULL);

INSERT INTO seguimiento (fecha, nota, asistencia, observaciones, id_alumno) VALUES
    ('2026-12-01', 7.50, TRUE,  'Buen progreso', 1),
    ('2026-12-01', NULL, FALSE, 'Falta justificada', 2),
    ('2026-12-02', 9.00, TRUE,  NULL, 3);
