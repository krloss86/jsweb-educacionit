package servlet;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import prestamos.domain.ClienteDAO;
import prestamos.domain.ClienteEntity;
import prestamos.dto.ClienteDTO;
import prestamos.infrastructure.MysqlClienteDAOImpl;

@WebServlet("/api/cliente")
public class ClienteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        ObjectMapper om = new ObjectMapper();
        ClienteDAO dao = new MysqlClienteDAOImpl();

        try {
            String idParam = req.getParameter("id");
            if (idParam != null) {
                ClienteEntity cliente = dao.buscarPorId(Integer.parseInt(idParam));
                if (cliente != null) {
                    resp.getWriter().print(om.writeValueAsString(cliente));
                } else {
                    resp.setStatus(404);
                    resp.getWriter().print("{\"error\":\"Cliente no encontrado\"}");
                }
            } else {
                List<ClienteEntity> clientes = dao.listar();
                resp.getWriter().print(om.writeValueAsString(clientes));
            }
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().print("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        ObjectMapper om = new ObjectMapper();
        ClienteDAO dao = new MysqlClienteDAOImpl();

        try {
            String nombre = req.getParameter("nombre");
            String apellido = req.getParameter("apellido");
            ClienteDTO dto = new ClienteDTO(nombre, apellido);
            ClienteEntity creado = dao.crear(dto);
            resp.setStatus(201);
            resp.getWriter().print(om.writeValueAsString(creado));
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().print("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
