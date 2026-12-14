package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/EliminarPersona")
public class EliminarPersona extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public EliminarPersona() {
        super();
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//1. Obtengo parámetros si me los envían
		Integer id = Integer.parseInt(request.getParameter("id"));
		
		//2. Hablo con el modelo para obtener los datos, si los necesito
		Persona.eliminar(id);
		
		//3. Envío los datos a la vista (no se necesita que este servlet haga algo, porque la lista ha se actualiza con el otro servlet)
		response.sendRedirect("listar");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
