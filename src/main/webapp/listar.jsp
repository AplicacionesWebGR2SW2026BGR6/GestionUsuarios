<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<title>Gestión de usuarios - Listar</title>
<link rel="stylesheet" href="css/estilos.css">
</head>
<body>
	<header>
		<h1>Gestión de usuarios - Listar</h1>
	</header>

	<main>
		<div class="acciones-barra">
			<a class="btn btn-primario" href="CrearPersona">Nueva persona</a>
		</div>

		<table>
			<thead>
				<tr>
					<th>Id</th>
					<th>Cédula</th>
					<th>Nombre</th>
					<th>Apellido</th>
					<th>Acciones</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="p" items="${personas}">
					<tr>
						<td><c:out value="${p.id}"/></td>
						<td><c:out value="${p.cedula}"/></td>
						<td><c:out value="${p.nombre}"/></td>
						<td><c:out value="${p.apellido}"/></td>
						<td>
							<a class="enlace-editar" href="ActualizarPersona?id=${p.id}">Editar</a>
							<span class="separador">|</span>
							<a class="enlace-eliminar" href="EliminarPersona?id=${p.id}">Eliminar</a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</main>
</body>
</html>