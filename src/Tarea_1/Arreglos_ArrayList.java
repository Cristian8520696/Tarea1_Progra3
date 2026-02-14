package Tarea_1;
import java.util.ArrayList;
import java.util.Arrays;
public class Arreglos_ArrayList {

	public static void main(String[] args) {
//principales diferencias entre arreglos y arraylist
//tamaño fijo vs dinamico	
int number[]= {1,2,3,4,5};//este es tamaño fijo, no se puede cambiar despues de definirlo.
System.out.println(Arrays.toString(number));

ArrayList<Integer> number2= new ArrayList<Integer>();
number2.add(10);
number2.add(100);
number2.add(1000);//aca si podemos agregar elementos despues de definirlo, tiene un tipo de tamaño dinamico
System.out.println(number2);

//tipos primitivos vs clases envolventes


int number3[]= {15,30,45,60};//aca se pueden almacenar datos primitivos directamente

ArrayList<Integer> number4=new ArrayList<Integer>();//aca solo se almacenan objetos, por eso se utiliza la clase envolvente integer en lugar del tipo primitivo int

//Metodos disponibles
//los arreglos no tiene metodos propios, se apoyan en la clase Arrays para operaciones 

int number5[]= {2,3,5,4,};
Arrays.sort(number5);
System.out.println(Arrays.toString(number5));

//Mientras los ArrayList tienen muchos metodos integrados
ArrayList<Integer> number6= new ArrayList<Integer>();
number6.add(10);
number6.add(20);//AGREGAR ELEMENTOS
System.out.println(number6.size());//MUESTRA TAMAÑO DEL ARRAYLIST
System.out.println(number6.contains(30));//DEVUELVE TRUE O FALSE DEPENDIENDO SI CONTIENE O NO EL VALOR QUE SE CONSULTO

//RENDIMIENTO
//ARREGLOS: Es mas rapido y consume menos memoria pero son menos flexibles
//ARRAYLIST:Es mas lento y consume mas memoria pero tiende a ser mas flexible


//CUANDO USAR CADA UNO
//ARREGLOS: Cuando el tamaño no cambien y necesite mayor rendimiento asi como trabajar con datos primitivos esta es la mejor opcion
//ARRAYLIST:Cuando el tamaño necesite ser modificado ya sea para eliminar o agregar elementos facilmente y necesite mas metodos de manipulacion esta es la mejor opcion


	}

}