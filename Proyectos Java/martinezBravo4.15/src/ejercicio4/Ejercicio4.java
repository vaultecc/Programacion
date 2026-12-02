/*
 * Objetivo: Un método que recibe unos valores y dice si el acceso a la beca es apto o no
 * Autor: Diego Martínez
 * Fecha: 01/12/2027
 */
package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {
	//Método para comprobar si cumple las condiciones para recibir la beca
	public static String accesoBecaUsa (int edad, double nota, double renta, boolean idioma) {
		String apto = "Apto";
		String noApto = "No apto";
		
		if (idioma == false) return noApto;
		else if (edad >30) return noApto;
		
		if (nota <5) return noApto;
		if (nota >9) return apto;
		
		if (nota >=6 && nota <= 8 && renta <20000) return apto;
		else return noApto;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		//Pedimos los datos por teclado
		System.out.println("Introduce tu edad:");
		int edad = teclado.nextInt();
		System.out.println("Introduce tu nota académica");
		double nota = teclado.nextDouble();
		System.out.println("Introduce tu renta");
		double renta = teclado.nextDouble();
		System.out.println("Introduce tu nivel de idioma(true/false)");
		boolean idioma= teclado.nextBoolean();
		//Mostramos el resultado con el método
		System.out.println(accesoBecaUsa(edad, nota, renta, idioma));
	}

}
