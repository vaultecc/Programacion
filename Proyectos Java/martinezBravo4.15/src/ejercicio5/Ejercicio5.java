/*
 * Objetivo: Un método llamado indicaMesDias que devuelve una cadena de texto con los días y nombre del mes indicado
 * Fecha: 02/12/2026
 * Autor: Diego Martínez
 */
package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {
	
	public static String posicionJugador (int numJugador, String nombre) {
		String resultado;
		
		if (numJugador==1) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como portero";
		 else if (numJugador >=2 && numJugador <=5) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como defensa";
		 else if (numJugador >=6 && numJugador<=8) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como centrocampista";
		 else if (numJugador>= 9 && numJugador<=11) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como delantero";
		 else if (numJugador>=12 && numJugador<=16) return resultado = nombre + ", con el dorsal " + numJugador + " jugara el proximo día como suplente";
		
		return resultado = "Número introducido incorrecto";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int numJugador;
		String nombre;
		
		System.out.println("Introduce un número del 1 al 16");
		numJugador = teclado.nextInt();
		System.out.println("Introduce tu nombre");
		nombre=teclado.next();
		
		System.out.println(posicionJugador(numJugador, nombre));
		
		
	}

}
