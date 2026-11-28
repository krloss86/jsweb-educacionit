package servlet;

import java.io.IOException;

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

            HttpSession session = req.getSession();
            session.setAttribute("clienteId", cliente.getId());
            session.setAttribute("clienteNombre", cliente.getNombre());
            session.setAttribute("clienteApellido", cliente.getApellido());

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
