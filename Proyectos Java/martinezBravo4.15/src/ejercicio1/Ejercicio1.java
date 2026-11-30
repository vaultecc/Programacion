/*
 * Objetivo: Crear un metodo que devuelva si los valores de los nombres son iguales o no
 * Autor: Diego Martínez
 * Fecha 29/11/2026
 */
package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {
	//Creamos el método para comparar los valores de los nombres
	public static boolean comparaNombres (String nombre1, String nombre2) {
		boolean nombresIguales= false;
		
		if (nombre1.equals(nombre2)) nombresIguales = true;
		
		return nombresIguales;
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		String nombre1, nombre2;
		int contador=0;
		//Pedimos los nombres por teclado y mostramos el resultado
		System.out.println("Introduce tu nombre");
		nombre1 = teclado.nextLine();
		System.out.println("Introduce tu nombre");
		nombre2 = teclado.nextLine();
		
		System.out.println(comparaNombres(nombre1, nombre2));

	}

}
