/*
 * Objetivo: El usuario introduce un número y el metodo devuelve el resultado con una cadena
 * Fecha: 02/12/2026
 * Autor: Diego Martínez
 */
package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
	//El método calcula la posición y le asigna una cadena al resultado.
	public static String posicionJugador (int numJugador, String nombre) {
		String resultado;
		
		if (numJugador==1) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como portero";
		 else if (numJugador >=2 && numJugador <=5) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como defensa";
		 else if (numJugador >=6 && numJugador<=8) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como centrocampista";
		 else if (numJugador>= 9 && numJugador<=11) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como delantero";
		 else if (numJugador>=12 && numJugador<=16) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como suplente";
		return resultado = "Número introducido incorrecto";//En caso de no estar en ninguna de las posiciones mostrara que el número es incorrecto
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int numJugador;
		String nombre;
		//Pedimos los datos por teclado
		System.out.println("Introduce un número del 1 al 16");
		numJugador = teclado.nextInt();
		System.out.println("Introduce tu nombre");
		nombre=teclado.next();
		//Llamamos al método con los resultados.
		System.out.println(posicionJugador(numJugador, nombre));
		
		teclado.close();
	}

}
