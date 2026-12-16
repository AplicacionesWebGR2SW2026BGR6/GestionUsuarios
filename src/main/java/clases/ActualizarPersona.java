package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/ActualizarPersona")
public class ActualizarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

    public ActualizarPersona() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Obtengo parámetros si me los envían
		String idParam = request.getParameter("id");
		if (idParam == null || idParam.trim().isEmpty()) {
		    response.sendRedirect("listar");
		    return;
		}

		Integer id;
		try {
		    id = Integer.parseInt(idParam.trim());
		} catch (NumberFormatException e) {
		    response.sendRedirect("listar");
		    return;
		}
		
		// 2. Hablo con el modelo para obtener los datos
		Persona enviada = Persona.getById(id);
		if (enviada == null) {
		    response.sendRedirect("listar");
		    return;
		}

		// 3. Envío los datos a la vista
		request.setAttribute("persona", enviada);
		request.getRequestDispatcher("actualizar.jsp").forward(request, response);
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// 1. Obtengo parámetros si me los envían
		request.setCharacterEncoding("UTF-8");
		String idParam = request.getParameter("id");
		String cedula = request.getParameter("cedula");
		String nombre = request.getParameter("nombre");
		String apellido = request.getParameter("apellido");

		if (idParam == null || cedula == null || nombre == null || apellido == null) {
		    response.sendRedirect("listar");
		    return;
		}

		cedula = cedula.trim();
		nombre = nombre.trim();
		apellido = apellido.trim();

		if (!Persona.datosValidos(cedula, nombre, apellido)) {
		    response.sendRedirect("listar");
		    return;
		}

		Integer id;
		try {
		    id = Integer.parseInt(idParam.trim());
		} catch (NumberFormatException e) {
		    response.sendRedirect("listar");
		    return;
		}

		// 2. Hablo con el modelo para actualizar
		Persona personaPorActualizar = new Persona(id, cedula, nombre, apellido);
		Persona.update(personaPorActualizar);

		// 3. Redirijo a la lista
		response.sendRedirect("listar");
	}

}
