
package clases;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/CrearPersona")
public class CrearPersona extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public CrearPersona() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("crear.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	// 1. Obtengo parámetros si me los envían
        request.setCharacterEncoding("UTF-8");

        String cedula = request.getParameter("cedula");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");

        if (cedula == null || nombre == null || apellido == null) {
            response.sendRedirect("listar");
            return;
        }

        cedula = cedula.trim();
        nombre = nombre.trim();
        apellido = apellido.trim();

     // 2. Hablo con el modelo para obtener los datos
        if (!Persona.datosValidos(cedula, nombre, apellido)) {
            response.sendRedirect("listar");
            return;
        }

        Persona personaPorCrear = new Persona(cedula, nombre, apellido);

        Persona.crear(personaPorCrear);
        
     // 3. Envío los datos a la vista
        response.sendRedirect("listar");
    }
}

