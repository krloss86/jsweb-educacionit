package servlet;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import prestamos.domain.CuentaDAO;
import prestamos.domain.CuentaEntity;
import prestamos.dto.CuentaDTO;
import prestamos.infrastructure.MysqlCuentaDAOImpl;

@WebServlet("/api/cuenta")
public class CuentaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        ObjectMapper om = new ObjectMapper();
        CuentaDAO dao = new MysqlCuentaDAOImpl();

        try {
            String idCliente = req.getParameter("idCliente");
            if (idCliente != null) {
                List<CuentaEntity> cuentas = dao.buscarPorCliente(Integer.parseInt(idCliente));
                resp.getWriter().print(om.writeValueAsString(cuentas));
            } else {
                resp.setStatus(400);
                resp.getWriter().print("{\"error\":\"Parametro idCliente requerido\"}");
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
        CuentaDAO dao = new MysqlCuentaDAOImpl();

        try {
            CuentaDTO dto = new CuentaDTO(
                req.getParameter("numero"),
                Integer.parseInt(req.getParameter("idMoneda")),
                req.getParameter("sucursal"),
                req.getParameter("tipo"),
                Integer.parseInt(req.getParameter("idCliente"))
            );
            CuentaEntity creada = dao.crear(dto);
            resp.setStatus(201);
            resp.getWriter().print(om.writeValueAsString(creada));
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().print("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
