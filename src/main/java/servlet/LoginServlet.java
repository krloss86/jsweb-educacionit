package servlet;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import prestamos.domain.ClienteDAO;
import prestamos.domain.ClienteEntity;
import prestamos.infrastructure.MysqlClienteDAOImpl;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");

        if (nombre == null || nombre.isBlank() || apellido == null || apellido.isBlank()) {
            req.setAttribute("error", "Nombre y apellido son requeridos");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
            return;
        }

        ClienteDAO dao = new MysqlClienteDAOImpl();
        try {
            ClienteEntity cliente = dao.buscarPorNombreApellido(nombre.trim(), apellido.trim());

            if (cliente == null) {
                req.setAttribute("error", "Cliente no encontrado");
                req.getRequestDispatcher("/login.jsp").forward(req, resp);
                return;
            }

            HttpSession session = req.getSession(true); // Crea una nueva sesión si no existe
            session.setMaxInactiveInterval(5 * 60 * 1000); // Configura el tiempo de inactividad a 0 segundos (sin límite)
            
            UserSessionData userSessionData = new UserSessionData(cliente.getId(), cliente.getNombre(), cliente.getApellido());            
            session.setAttribute(USER_SESSION_ENUM.USER_DATA.name(), userSessionData);
            
            /*
            Iterator<String> claves = session.getAttributeNames().asIterator();
            while(claves.hasNext()) {
				String clave = claves.next();
				Object objeto = session.getAttribute(clave);
				System.out.println("Clave de session: " + clave);
			}
            */
            resp.sendRedirect(req.getContextPath() + "/private/prestamos.jsp");

        } catch (Exception e) {
            req.setAttribute("error", "Error al buscar cliente: " + e.getMessage());
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("logout".equals(action)) {
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }
        req.getRequestDispatcher("/login.jsp").forward(req, resp);
    }
}
