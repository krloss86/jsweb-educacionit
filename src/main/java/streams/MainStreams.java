package streams;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Stream;

public class MainStreams {

	public static void main(String[] args) {

		Collection<Integer> edades = List.of(10, 20, 30, 40, 50, 60, 70, 80, 90, 100);
		
		Stream<Integer> edadesStream = edades.stream();
		
		// funcion lambda
		//SumaLambda claseSumar= new ClaseSuma();
		//int res2 = claseSumar.suma(5, 10);
		
		SumaLambda sumaLambda = (a , b) -> a + b; // definición de la función lambda
		int res = sumaLambda.suma(5, 10);
		
		MyExp myExp = a -> (Integer)a + 10; // definición de la función lambda
		MyExp myExp2 = a -> (Double)a + 10; // definición de la función lambda
		MyExp myExp3 = a -> (Float)a + 10; // definición de la función lambda
		
		MyGenericExp<Integer, Integer> myGenericExp = a -> a + 10; // definición de la función lambda
		MyGenericExp<Integer, String> myGenericExp2 = a -> "El resultado es: " + (a + 10); // definición de la función lambda
		
		System.out.println(myGenericExp2.myExp(10));
		//obtengo > 30
		
		//obtengo el promedio de todas las edades
		
		//¿obtengo la suma de todas las edades?

		List<Integer> mayoresA30 = new ArrayList<>();		
		for (Integer edad : edades) {
			if(edad > 30) {
				mayoresA30.add(edad);
			}
		}
		
		int suma = 0;
		for (Integer edad : edades) {
			suma += edad;
		}
		double promedio = suma / edades.size();
		
		int sumaTodas = 0;
		for (Integer edad : edades) {	
			sumaTodas += edad;
		}
		System.out.println("Edades mayores a 30: " + mayoresA30);
		System.out.println("Promedio de edades: " + promedio);
		System.out.println("Suma de todas las edades: " + sumaTodas);
	}

}
