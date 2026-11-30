/*
 * Objetivo: Un método llamado indicaMesDias que devuelve una cadena de texto con los días y nombre del mes indicado
 * Fecha: 30/11/2026
 * Autor: Diego Martínez
 */
package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {
	//Creamos el método que indique el mes y sus días en caso de ser un mes valido
	public static String indicaMesDias (int diaMes) {
		String resultado="";
		if (diaMes <1 || diaMes >12) resultado = "Mes no válido";
		switch (diaMes) {
		case 1:
			resultado = "Enero, 31 días";
			break;
		case 2:
			resultado = "Febrero, 28 dias";
			break;
		case 3:
			resultado = "Marzo, 31 días";
			break;
		case 4:
			resultado = "Abril, 30 días";
			break;
		case 5:
			resultado = "Mayo, 31 días";
			break;
		case 6:
			resultado = "Junio, 30 días";
			break;
		case 7:
			resultado = "Julio, 31 días";
			break;
		case 8:
			resultado = "Agosto, 31 días";
			break;
		case 9:
			resultado = "Septiembre, 30 días";
			break;
		case 10: 
			resultado = "Octubre, 31 días";
			break;
		case 11:
			resultado = "Noviembre , 30 días";
			break;
		case 12:
			resultado = "Diciembre, 31 días";
			break;
		}
		return resultado;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int diaMes;
		//Introducimos el valor del mes por teclado y mostramos el resultado mediante el método
		System.out.println("Introduce un valor entero (1 a 12)");
		diaMes = teclado.nextInt();
		System.out.println(indicaMesDias(diaMes));
	}

}
