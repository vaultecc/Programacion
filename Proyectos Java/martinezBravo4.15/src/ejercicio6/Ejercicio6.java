/*
 * Objetivo: Un programa con un método que devuelva si ha pasado la auditoría si cumple las condiciones
 * Fecha: 02/12/2026
 * Autor: Diego Martínez
 */
package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		String proyectosT;
		boolean proyectosTerminados;
		
		do {
			System.out.println("La empresa ha terminado todos los proyectos (Si/No)");
			proyectosT=teclado.next();
		} while (!proyectosT.equalsIgnoreCase("Si") && !proyectosT.equalsIgnoreCase("No"));
		
		if (proyectosT.equalsIgnoreCase("Si")) {
			
		}
		

	}

}
