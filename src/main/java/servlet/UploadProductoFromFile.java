package servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.databind.ObjectMapper;

import clase6.ArticuloDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import producto.crear.domain.ProductoRequest;
import producto.crear.domain.ResultadoValidacion;
import producto.crear.infrastructure.MysqlProductoDAOImpl;
import producto.crear.infrastructure.ProductoRequestValidador;
import producto.crear.infrastructure.ProductoService;
import servlet.parsers.BaseParser;
import servlet.parsers.CSVParse;
import servlet.parsers.IParseable;
import servlet.parsers.ParserBuilders;

@WebServlet("/upload")
@MultipartConfig(maxFileSize = 1024 * 1024 * 5) // 5 MB
public class UploadProductoFromFile extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		//1) ¿como recibimos un archivo? desde el cliente
		Part partCSV = req.getPart("file");
		
		int idx = partCSV.getSubmittedFileName().lastIndexOf(".");
		String ext = partCSV.getSubmittedFileName().substring(idx+1, partCSV.getSubmittedFileName().length());
		
		IParseable<Collection<ProductoRequest>> parser = new ParserBuilders().buildParse(ext);//xlsx		
		
		//sacando la clase base de la clase que implementa la interface
		//BaseParser -> CSVParse -> IParseable
		((BaseParser)parser).setInputStream(partCSV.getInputStream());
		
		Collection<ProductoRequest> articulos = parser.parse(); // se lanza un runtime exception	
				
		Collection<ProductoRequest> oks = new ArrayList<>();
		Map<String,ResultadoValidacion> mapaDeErrorXRegistro = new HashMap<>();
		
		//valido
		if(!articulos.isEmpty()) {
						
			ProductoRequestValidador validador = new ProductoRequestValidador();
			for(ProductoRequest obj : articulos ) {
				ResultadoValidacion res = validador.validate(obj);
				if(res.hayErrores()) {
					mapaDeErrorXRegistro.put(obj.getCodigo()+"-"+obj.getTitulo(),res);
				}else {
					oks.add(obj);
				}
			}			
		}
			
		if(!oks.isEmpty()) {
			//guardar todos los datos
			ProductoService productoService = new ProductoService(new MysqlProductoDAOImpl());
			//todos los ok insertarlos
			for(ProductoRequest request: oks) {
				try {
					productoService.crearProducto(
							new ArticuloDTO(
									request.getTitulo(), 
									request.getCodigo(), 
									request.getPrecio(), 
									request.getTipo()
								)
							);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
		
		//este es el que se convierte a json y se manda el frontend
		Map<String, Object> maparesultado = new HashMap<>();
		maparesultado.put("ok", oks.size());
		maparesultado.put("fails", mapaDeErrorXRegistro);

		ObjectMapper om = new ObjectMapper();
		resp.getWriter().print(om.writeValueAsString(maparesultado));		
	}
}
