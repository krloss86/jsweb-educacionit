package servlet;

import java.io.IOException;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import prestamos.domain.TasaDAO;
import prestamos.domain.TasaEntity;
import prestamos.infrastructure.MysqlTasaDAOImpl;

@WebServlet("/api/tasa")
public class TasaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        ObjectMapper om = new ObjectMapper();
        TasaDAO dao = new MysqlTasaDAOImpl();

        try {
            List<TasaEntity> tasas = dao.listar();
            resp.getWriter().print(om.writeValueAsString(tasas));
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().print("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
