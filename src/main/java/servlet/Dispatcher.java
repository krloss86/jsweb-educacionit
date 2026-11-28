package servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/dispatcher")
public class Dispatcher extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String atr = req.getParameter("atr");
		
		System.out.println(atr);
		
		//desde el servlet podemos setear atributos que luego podemos recuperar en el jsp
		req.setAttribute("valorGrabadoEnElServlet", "Hola desde el servlet");
		
		req.getRequestDispatcher("comprobantes.jsp").include(req, resp);

		//incude agrega lo que hay en el jsp dentro del servlet, forward te manda hacia el jsp y no vuelve al servlet
		System.out.println(req.getAttribute("otroValor"));
		
		req.getRequestDispatcher("comprobantes.jsp").forward(req, resp);
	}
}
