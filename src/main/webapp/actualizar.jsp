<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Gestión de usuarios - Actualizar</title>
<link rel="stylesheet" href="css/estilos.css">
</head>
<body>
	<header>
		<h1>Gestión de usuarios - Actualizar</h1>
	</header>

	<main>
		<form action="ActualizarPersona" method="POST">
			<fieldset>
				<legend>Editar usuario</legend>

				<div class="campo">
					<label for="id">Id</label>
					<input type="text" id="id" name="id" value="${fn:escapeXml(persona.id)}" readonly>
				</div>

				<div class="campo">
					<label for="cedula">Cédula</label>
					<input type="text" id="cedula" name="cedula" value="${fn:escapeXml(persona.cedula)}" maxlength="10" pattern="[0-9]{10}" inputmode="numeric" title="La cédula debe tener 10 dígitos numéricos" required>
				</div>

				<div class="campo">
					<label for="nombre">Nombre</label>
					<input type="text" id="nombre" name="nombre" value="${fn:escapeXml(persona.nombre)}" maxlength="100" required>
				</div>

				<div class="campo">
					<label for="apellido">Apellido</label>
					<input type="text" id="apellido" name="apellido" value="${fn:escapeXml(persona.apellido)}" maxlength="100" required>
				</div>

				<div class="acciones-form">
					<button class="btn btn-primario" type="submit">Actualizar</button>
					<a class="btn btn-secundario" href="listar">Volver</a>
				</div>
			</fieldset>
		</form>
	</main>
</body>
</html>