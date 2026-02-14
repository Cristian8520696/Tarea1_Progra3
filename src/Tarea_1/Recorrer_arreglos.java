package Tarea_1;

public class Recorrer_arreglos {

	public static void main(String[] args) {
//Recorrido 1. For, estructura de repeticion que recorre el arreglo utilizando un indice
		
		
	int number1[]= {20,40,60,80,100};
	for (int i=0; i < number1.length;i++) {
		System.out.println(number1[i]);
	}
//Recorrido 2. for-each, es una estructura de repeticion que recorre automaticamente cada elemento sin usar indices, se utiliza cuandoo solo se necesitan valores y no posicion
	
	int number2[]= {200,300,400,500,600};
	for(int number : number2) 
	{System.out.println(number);}
	
	
//Recorrido 3. While es una estructura de repeticion que se ejecuta mientras se cumpla una condicion
	
	int number3[]= {1000,2000,3000,4000};
	int i=0;
	
	while(i<number3.length) {
		System.out.println(number3[i]);
		i++;
	}
	}

}
