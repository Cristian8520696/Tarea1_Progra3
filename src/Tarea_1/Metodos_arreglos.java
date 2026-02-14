package Tarea_1;

import java.util.Arrays;

public class Metodos_arreglos {

	public static void main(String[] args) {
//Metodo 1. sort, sort ordena el arreglo de menor a mayor.
	int number[]= {10,4,12,5};
	Arrays.sort(number);
	System.out.println(Arrays.toString(number));
	
//método 2. toString, convierte el arreglo en un string para poder imprimirlo, es muy util cuando tenemos la necesidad de imprimir todo el arreglo y no solo un indice en especifico
	int number2[]= {1,2,3,4};
	System.out.println(Arrays.toString(number2));
	
//metodo 3. binarySearch, sirve para buscar un valor en un arreglo, para ello el arreglo debe de estar ordenado
	int number3[]= {1,2,3,4,5,6};
	int position= Arrays.binarySearch(number3, 2);
	System.out.println(position);//devuelve el 1 porque manda la posicion o indice no el numero guardado en el arreglo
	
// metodo 4. equals, compara si dos arreglos tienen los mismos valores y devuelve un true o un false
	int number4[]= {10,20,30,40};
	int number5[]= {10,20,30,50};
	boolean iguales= Arrays.equals(number4, number5);
	System.out.println(iguales);
	
//metodo 5. copyOfRange, copia un rango especifico del arreglo
	int number6[]= {100,200,300,400,500,600};
	int[] part= Arrays.copyOfRange(number6, 1, 4);
	System.out.println(Arrays.toString(part));//copia desde indice 1 hasta indice 3, el indice 4 ya no lo toma en cuenta, siempre es -1.
		}
}
