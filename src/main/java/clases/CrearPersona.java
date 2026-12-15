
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

        request.setCharacterEncoding("UTF-8");

        String cedula = request.getParameter("cedula");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");

        if (cedula == null || cedula.trim().isEmpty()
                || nombre == null || nombre.trim().isEmpty()
                || apellido == null || apellido.trim().isEmpty()) {

            response.sendRedirect("listar");
            return;
        }

        Persona personaPorCrear = new Persona(cedula, nombre, apellido);

        Persona.crear(personaPorCrear);

        response.sendRedirect("listar");
    }
}

