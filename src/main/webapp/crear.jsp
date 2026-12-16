<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Gestión de usuarios - Crear</title>
<link rel="stylesheet" href="css/estilos.css">
</head>
<body>
	<header>
		<h1>Gestión de usuarios - Crear</h1>
	</header>

	<main>
		<form action="CrearPersona" method="POST">
			<fieldset>
				<legend>Nuevo usuario</legend>

				<div class="campo">
					<label for="cedula">Cédula</label>
					<input type="text" id="cedula" name="cedula" maxlength="10" pattern="[0-9]{10}" inputmode="numeric" title="La cédula debe tener 10 dígitos numéricos" required>
				</div>

				<div class="campo">
					<label for="nombre">Nombre</label>
					<input type="text" id="nombre" name="nombre" maxlength="100" required>
				</div>

				<div class="campo">
					<label for="apellido">Apellido</label>
					<input type="text" id="apellido" name="apellido" maxlength="100" required>
				</div>

				<div class="acciones-form">
					<button class="btn btn-primario" type="submit">Guardar</button>
					<a class="btn btn-secundario" href="listar">Volver</a>
				</div>
			</fieldset>
		</form>
	</main>
</body>
</html>