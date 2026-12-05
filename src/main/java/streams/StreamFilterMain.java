package streams;

import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public class StreamFilterMain {

	public static void main(String[] args) {
		Collection<Integer> edades = List.of(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);

		//Stream<Integer> edadesStream = edades.stream();//crea el stream a partir de la colección edades
		
		//aplica las funciones intermedias, perimite encadenar varias operaciones sobre el stream, y devuelve un nuevo stream con los elementos que cumplen la condición	 
		//Stream<Integer> mayoresA30Stream = edadesStream.filter(edad -> edad > 30);//filtra los elementos del stream que cumplen la condición

		//aplica la función terminal, que es la que cierra el stream y devuelve un resultado final
		//List<Integer> lista = mayoresA30Stream.toList();
		
		//System.out.println(lista);
		
	
		//paso reducido
		List<Integer> lista2  = edades.stream()//crea el stream a partir de la colección edades
				.filter(edad -> edad > 30) //intermedia
				.toList();//terminal
		System.out.println(lista2);
	}

}
