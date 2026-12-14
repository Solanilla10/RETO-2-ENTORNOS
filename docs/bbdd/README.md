# Documentación de la base de datos

La base de datos se llama `aek` y guarda los cursos, los grupos, los profesores, los alumnos, las matrículas y el seguimiento de cada alumno.

- [Diagrama E-R](modelo-relacional.md#diagrama-e-r) (está hecho con Mermaid y GitHub lo dibuja solo)
- [Modelo relacional](modelo-relacional.md)
- [Diccionario de datos](diccionario-datos.md)
- [Scripts SQL](../../bbdd/sql/)

## Cómo crear la base de datos desde cero

**Hace falta:** MySQL 8.0.16 o más nuevo (con versiones anteriores los `CHECK` no se comprueban) y un usuario que pueda crear bases de datos. En Windows, si no encuentra el comando `mysql`, hay que poner la ruta entera: `"C:/Program Files/MySQL/MySQL Server 8.0/bin/mysql"`.

> ⚠️ `01-esquema.sql` empieza con `DROP DATABASE IF EXISTS aek`, así que si ya tenías una base `aek` la borra.

### Desde la terminal

Desde la carpeta principal del repositorio:

1. Crear la base de datos y las tablas (el script ya crea la base `aek`):

   ```bash
   mysql -u root -p < bbdd/sql/01-esquema.sql
   ```

2. Meter los datos de prueba:

   ```bash
   mysql -u root -p aek < bbdd/sql/02-datos-prueba.sql
   ```

3. Comprobar que está todo:

   ```bash
   mysql -u root -p aek -e "SHOW TABLES;"
   ```

   Tienen que salir 6 tablas: `alumno`, `curso`, `grupo`, `matricula`, `profesor` y `seguimiento`.

### Desde MySQL Workbench

1. *File → Open SQL Script…*, abrir `bbdd/sql/01-esquema.sql` y darle al rayo ⚡.
2. Hacer lo mismo con `bbdd/sql/02-datos-prueba.sql`.
3. Refrescar el panel *Schemas*. Tiene que aparecer `aek` con las 6 tablas.

## Probado por

| Fecha | Quién | Resultado |
| --- | --- | --- |
