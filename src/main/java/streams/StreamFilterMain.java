package streams;

import java.math.BigInteger;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class StreamFilterMain {

	public static void main(String[] args) {
		Collection<Integer> edades = List.of(100, 1, 20, 30, 40, 50, 60, 70, 80, 90);
		//     1 * 100 | 100 + 1 |  100 + 20 | 120 + 30
		//[1]  [100]   -> [100] -> [120] -> 150 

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
		//System.out.println(lista2);
		
		//map()
		//convertir  f(x) map(x) 
		//Math.ceil(0)
		//Math.floor(0)
		//Math.ra
		List<Double> ent1 = edades.stream().map(x -> x * 1.1).toList();
		
		System.out.println(ent1);
		
		//usar el record en el map
		//f(int) map(p, new Algo(p1,p2...pn)) - List<EjemploMap>
		
		List<EjemploMap> records = edades.stream()
			.map(x -> new EjemploMap("Nombre"+x , x * 1.1) )
			.toList();
		
		records.forEach(x -> System.out.println(x));
		
		//contar algo dentro del stream
		//Select count(x)...
		
		System.out.println(edades.stream().count());//10 ELEMENTOS
		
		//quiero contar los > 50
		long mayoresa50 = edades.stream()
			.filter(x -> x > 50)
			.count();
		System.out.println(mayoresa50);
		
		//odenar
		//a - b
		// < 0
		// 0
		// > 0
		List<Integer> ordenNatural = edades.stream().sorted() .toList();
		System.out.println(ordenNatural);
		
		
		List<Integer> ordenReverso = edades.stream().sorted(Comparator.reverseOrder()).toList();
		System.out.println(ordenReverso);
		
		double suma =  edades.stream()
				.mapToDouble(Integer::longValue) // method reference
				.reduce(1, (a,b) -> a * b);
		
		System.out.println(suma);
		
		
		//BigInteger
		BigInteger produBigInteger = edades.stream()
				.map(BigInteger::valueOf)
				.reduce(BigInteger.ONE, BigInteger::multiply);
		System.out.println("produBigInteger" + produBigInteger);
		
		List<String> nombres = List.of("carlos","maria","pedro","juan");
		
		System.out.println(nombres.stream()
			.map(x -> x.substring(0, 3))
			.sorted(Comparator.reverseOrder())
			.toList()
			.stream()
				.reduce("", (a,b) -> b.concat(a))
		);
	}

}
