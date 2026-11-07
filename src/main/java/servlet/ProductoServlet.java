package servlet;

import java.io.IOException;

import com.fasterxml.jackson.databind.ObjectMapper;

import clase6.ArticuloDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import producto.crear.domain.ArticuloEntity;
import producto.crear.domain.ProductoDAO;
import producto.crear.infrastructure.MysqlProductoDAOImpl;


@WebServlet("/producto")
public class ProductoServlet extends HttpServlet{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		ProductoDAO dao = new MysqlProductoDAOImpl();
		
		String codigo = req.getParameter("codigo");
		ArticuloEntity articulos = null;
		try {
			articulos =  dao.buscarProducto(Integer.parseInt(codigo));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if(articulos != null) {
			ObjectMapper om = new ObjectMapper();
			//escribir en la reponse hacia el front
			resp.getWriter().print(om.writeValueAsString(articulos));
		}else {
			resp.getWriter().print("No hay datos");
		}
		
		//json
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//recibo los datos desde el html o frontend
		String titulo = req.getParameter("titulo");
		String codigo = req.getParameter("codigo");
		Double precio = Double.parseDouble(req.getParameter("precio"));
		Integer tipo = Integer.parseInt(req.getParameter("tipo"));
		
		ArticuloDTO dto = new ArticuloDTO(titulo, codigo, precio, tipo);
		
		ProductoDAO dao = new MysqlProductoDAOImpl();
		
		try {
			ArticuloEntity entity = dao.crearProducto(dto);
			resp.setStatus(201);//indica que el POST se ejecuto correctament y se creo el recurso del lado de servidor
			getServletContext().getRequestDispatcher("/").forward(req, resp);
		} catch (Exception e) {
			e.printStackTrace();
			resp.setStatus(500);//indica que el POST se ejecuto correctament y se creo el recurso del lado de servidor
			resp.getWriter().write("Error creano el articulo" + e.getMessage());
		}
	}
}
