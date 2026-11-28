package servlet;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import prestamos.application.SimuladorPrestamo;
import prestamos.dto.SimulacionResultadoDTO;
import prestamos.infrastructure.MysqlClienteDAOImpl;
import prestamos.infrastructure.MysqlCuentaDAOImpl;
import prestamos.infrastructure.MysqlMonedaDAOImpl;
import prestamos.infrastructure.MysqlTasaDAOImpl;

@WebServlet("/api/simulacion")
public class SimulacionServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");
        ObjectMapper om = new ObjectMapper();

        try {
            int idCliente = Integer.parseInt(req.getParameter("idCliente"));
            int idMoneda = Integer.parseInt(req.getParameter("idMoneda"));
            double monto = Double.parseDouble(req.getParameter("monto"));
            int cuotas = Integer.parseInt(req.getParameter("cuotas"));

            SimuladorPrestamo simulador = new SimuladorPrestamo(
                new MysqlClienteDAOImpl(),
                new MysqlCuentaDAOImpl(),
                new MysqlMonedaDAOImpl(),
                new MysqlTasaDAOImpl()
            );

            SimulacionResultadoDTO resultado = simulador.simular(idCliente, idMoneda, monto, cuotas);
            resp.getWriter().print(om.writeValueAsString(resultado));

        } catch (IllegalArgumentException e) {
            resp.setStatus(400);
            resp.getWriter().print("{\"error\":\"" + e.getMessage() + "\"}");
        } catch (Exception e) {
            resp.setStatus(500);
            resp.getWriter().print("{\"error\":\"" + e.getMessage() + "\"}");
        }
    }
}
