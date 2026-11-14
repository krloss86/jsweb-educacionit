package servlet.parsers;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;

import producto.crear.domain.ProductoRequest;

public class CSVParse implements IParseable<Collection<ProductoRequest>>{
	
	private InputStream inputStream;
	
	public CSVParse() {
		//lo dejo porque en el builder despues lo necesito 
	}
	
	public CSVParse(InputStream inputStream) {
		if(inputStream == null) {
			throw new RuntimeException("CSV IS IS NULL");
		}
		this.inputStream = inputStream;
	}
	
	//no lo paso por constructor sino por setter
	
	@Override
	public Collection<ProductoRequest> parse() throws GenericParseExeption {
		Collection<ProductoRequest> articulos = new ArrayList<>();
		
		try {
			try (BufferedReader reader = new BufferedReader(
					new InputStreamReader(
						this.inputStream)
					) 
				) {
			
				String linea;//
				//id;titulo;codigo;tipo 1 lectura -> skipeo
				
				linea = reader.readLine();//1 lectura, con esto evito validar dentro del while
				while((linea = reader.readLine()) != null) {
					//MICROFONO,MIC000;150000;1
					String[] array = linea.split(";");//[0,1,2,3]
					String titulo = array[0];
					String codigo = array[1];
					Double precio = Double.parseDouble(array[2]);
					Integer tipo = Integer.parseInt(array[3]);
					ProductoRequest newArticulo = new ProductoRequest(titulo, codigo, precio, tipo); 
					articulos.add(newArticulo);
				}
			}
		}catch (Exception e) {
			throw new GenericParseExeption(e);
		}
			
		return articulos;
	}
	
	public void setInputStream(InputStream is) {
		if(is == null) {
			throw new RuntimeException("CSV IS IS NULL");
		}
		this.inputStream = is;
	}
}
