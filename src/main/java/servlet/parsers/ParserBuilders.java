package servlet.parsers;

import java.util.Collection;

import producto.crear.domain.ProductoRequest;

public class ParserBuilders {

	//ver como evitar el warning
	public IParseable<Collection<ProductoRequest>> buildParse(String tipo) {//cambiar por enum
		
		//lo que se instancie y retorne es lo que debe implementar IParseable
		//y como lo que se va a instanciar son parser
		if("csv".equals(tipo)) {
			return new CSVParse();
		}
		
		if(tipo.equals("xlsx")) {
			return new XLSXParse();
		}
		
		if(tipo.equals("docx")) {
			return new XLSXParse();
		}
		
		throw new GenericParseExeption(new Exception("Tipo invalido" + tipo));
	}
}
