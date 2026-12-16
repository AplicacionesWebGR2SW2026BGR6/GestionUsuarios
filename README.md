# Gestión de Usuarios

Aplicación web en Java con persistencia en MySQL para gestionar registros de la tabla `persona` (Listar, Crear, Actualizar y Eliminar).

> **Nota:** Aunque HTML impide entradas inválidas (ej. cédula de menos de 10 dígitos), el controlador valida nuevamente los datos y redirige a la lista sin aplicar cambios si recibe una petición errónea.

## Tecnologías

- **Java:** 17 o superior
- **Servidor:** Apache Tomcat v10.1 (Jakarta EE / JSTL 3.0)
- **Gestión de dependencias:** Maven (vía Eclipse)
- **Base de datos:** MySQL (compatible con MySQL Server 8.x y XAMPP/MariaDB)

## Requisitos previos

1. Tener **JDK 17 o superior** y **Apache Tomcat v10.1** configurados en Eclipse.
2. Tener un servidor **MySQL** activo en el puerto `3306` (MySQL Server o XAMPP).

## Configuración inicial

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com/AplicacionesWebGR2SW2026BGR6/GestionUsuarios
   ```
2. **Crear la base de datos:**
   - Ejecuta el archivo `db/schema.sql` en MySQL Workbench, phpMyAdmin o consola MySQL.
   - Esto crea la base de datos `gestion_usuarios`, la tabla `persona` (con `id` autoincremental) y el usuario de desarrollo definido en el script.
3. **Importar en Eclipse:**
   - `File` → `Import...` → `Maven` → `Existing Maven Projects` → seleccionar la carpeta `GestionUsuarios`.
   - Clic derecho en el proyecto → `Maven` → `Update Project...` para descargar el driver `mysql-connector-j`.
4. **Verificar conexión:**
   - Por defecto usa `localhost:3306`, base de datos `gestion_usuarios`, usuario `gestion_user` y contraseña `gestion123`. Ajustar en `src/main/java/clases/Conexion.java` si es necesario.
5. **Ejecutar:**
   - Clic derecho en el proyecto → `Run As` → `Run on Server` (Apache Tomcat v10.1).
   - Abrir en el navegador: `http://localhost:8080/GestionUsuarios/`

## Estructura principal

- `db/schema.sql` — Script de creación de la base de datos y tabla `persona`.
- `src/main/java/clases/Conexion.java` — Conexión JDBC a MySQL.
- `src/main/java/clases/Persona.java` — Modelo y operaciones CRUD sobre MySQL.
- `src/main/java/clases/GestionUsuarios.java` — Servlet `/listar`.
- `src/main/java/clases/CrearPersona.java` — Servlet `/CrearPersona`.
- `src/main/java/clases/ActualizarPersona.java` — Servlet `/ActualizarPersona`.
- `src/main/java/clases/EliminarPersona.java` — Servlet `/EliminarPersona`.
- `src/main/webapp/` — Vistas `index.html`, `listar.jsp`, `crear.jsp` y `actualizar.jsp`.

## Organización del equipo

- **Juan Chugá (`main`):** Base de datos, `Conexion.java`, configuración Maven/Git, coordinación de merges y pruebas finales.
- **Eliana Pinargote (`feat/persona-lectura-update`):** Métodos `Listar`, `getById` y `update` en `Persona.java`.
- **Lenin Jeréz(`feat/crear-eliminar`):** Servlet `CrearPersona.java` y métodos `crear` y `eliminar` en `Persona.java`.
- **Bryan Ayala (`feat/vistas-y-servlets`):** Vista `crear.jsp`, actualización de `listar.jsp` / `actualizar.jsp` y validaciones en los servlets existentes.

Grupo 6 - GR2SW
