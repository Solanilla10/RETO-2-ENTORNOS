# Documentación de la base de datos

Base de datos `aek` de la academia de euskera: cursos, grupos, profesorado, alumnado, matrículas y seguimiento.

- [Diagrama E-R](modelo-relacional.md#diagrama-e-r) (Mermaid, se dibuja en GitHub)
- [Modelo relacional](modelo-relacional.md)
- [Diccionario de datos](diccionario-datos.md)
- [Scripts SQL](../../bbdd/sql/)

## Cómo reconstruir la base de datos

**Requisitos:** MySQL 8.0.16 o superior (para que se comprueben los `CHECK`) y un usuario con permiso para crear bases de datos. Si en Windows no se encuentra el comando `mysql`, usad la ruta completa: `"C:/Program Files/MySQL/MySQL Server 8.0/bin/mysql"`.

> ⚠️ `01-esquema.sql` empieza con `DROP DATABASE IF EXISTS aek`: si ya teníais una base `aek`, se borra.

### Opción A · Terminal

Desde la raíz del repositorio:

1. Crear la base de datos y las tablas (el script crea la base `aek`):

   ```bash
   mysql -u root -p < bbdd/sql/01-esquema.sql
   ```

2. Cargar los datos de prueba:

   ```bash
   mysql -u root -p aek < bbdd/sql/02-datos-prueba.sql
   ```

3. Comprobar:

   ```bash
   mysql -u root -p aek -e "SHOW TABLES;"
   ```

   Deben aparecer 6 tablas: `alumno`, `curso`, `grupo`, `matricula`, `profesor` y `seguimiento`.

### Opción B · MySQL Workbench

1. *File → Open SQL Script…*, abrir `bbdd/sql/01-esquema.sql` y ejecutarlo con el rayo ⚡.
2. Lo mismo con `bbdd/sql/02-datos-prueba.sql`.
3. Refrescar el panel *Schemas*: aparece la base `aek` con sus 6 tablas.

## Probado por

| Fecha | Quién | Resultado |
| --- | --- | --- |
