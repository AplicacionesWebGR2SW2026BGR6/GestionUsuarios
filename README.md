# Gestión de Usuarios

Aplicación web en Java con persistencia en MySQL para gestionar registros de la tabla `persona` (Listar, Crear, Actualizar y Eliminar).

<mark>Aunque HTML se encarga de no permitir entradas de datos inválidas (ej. Cédula de 8 dígitos), el controlador redirige a la lista de usuarios y cancela la acción si se produce una inserción errónea.</mark>

## Tecnologías

- **Java:** 25
- **Servidor:** Apache Tomcat v10.1 (Jakarta EE / JSTL 3.0)
- **Gestión de dependencias:** Maven (vía Eclipse)
- **Base de datos:** MySQL (compatible con MySQL Server 8.x y XAMPP/MariaDB)

## Requisitos previos

1. Tener **JDK 25** y **Apache Tomcat v10.1** configurados en Eclipse.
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
   - Ajustar puerto, usuario o contraseña en `src/main/java/clases/Conexion.java` si es necesario.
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
