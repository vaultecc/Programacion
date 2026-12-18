package utilizandoObjetos3;

import libtarea3.Bombo;
import libtarea3.Utilidades;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1. Intento de creación y llenado
		
		//1.1 Valores erroneos
		// 1.1.1
		System.out.println("-----SALIDA DE ERRORES-----");
		try {
			Bombo bombo1 = new Bombo(Bombo.MINIMA_CAPACIDAD-1);
		} catch (IllegalArgumentException ex1) {
			System.out.printf("Error: %s%n", ex1.getMessage());
		}
		
		// 1.1.2
		try {
			Bombo bombo2 = new Bombo(Bombo.MAXIMA_CAPACIDAD+1);
		} catch (IllegalArgumentException ex1) {
			System.out.printf("Error: %s%n", ex1.getMessage());
		}
		
		// 1.2 Valores válidos
		
		// 1.2.1
		Bombo bombo1= new Bombo();
		// 1.2.2
		Bombo bombo2= new Bombo();
		try {
			bombo2 = new Bombo(15);
		} catch (IllegalArgumentException ex1) {
			System.out.printf("Error: %s%n", ex1.getMessage());
		}
		
		// 1.2.3
		System.out.println("-----MOSTRAMOS LA INFORMACIÓN-----");
		
		// 1.2.3.1
		System.out.printf("Estado actual del bombo: %s%n", bombo2.toString());
		
		// 1.2.3.2
		System.out.printf("Listado de bolas extraidas: %s%n", bombo2.getBolasExtraidas());
		
		// 1.2.3.3
		System.out.printf("Bolas extraidas del bombo: %d%n", bombo2.getCantidadBolasExtraidas());
		
		// 1.2.3.4
		System.out.printf("Listado de bolas restantes: %s%n", bombo2.getBolasRestantes());
		
		// 1.2.3.5
		System.out.printf("Bolas restantes del bombo: %s%n", bombo2.getCantidadBolasRestantes());
		
		// 2. Pruebas de extracción
		System.out.println("-----EXTRAEMOS LAS BOLAS-----");
		
		// 2.1
		System.out.println("Extracción de bolas del Bombo 2");
		for (int i = 0; i< bombo2.getCapacidad(); i++) {
			try {
				System.out.printf("Ha salido la bola: %d%n", bombo2.extraerBola()); 
			} catch (IllegalStateException ex1) {
				System.out.printf("Error: %s%n", ex1.getMessage());
			}
			Utilidades.esperar(1);
		}
		System.out.printf("%n -----MOSTRAMOS LA INFORMACION----- %n");
		System.out.printf("Estado actual del bombo: %s%n", bombo2.toString());
		System.out.printf("Listado de bolas extraidas: %s%n", bombo2.getBolasExtraidas());
		System.out.printf("Bolas extraidas del bombo: %d%n", bombo2.getCantidadBolasExtraidas());
		System.out.printf("Listado de bolas restantes: %s%n", bombo2.getBolasRestantes());
		System.out.printf("Bolas restantes del bombo: %s%n", bombo2.getCantidadBolasRestantes());
		
		// 2.2
		System.out.printf("%n -----REINICIO DEL BOMBO----- %n");
		bombo2.reset();
		System.out.printf("Estado actual del bombo: %s%n", bombo2.toString());
		
		// 2.3
		System.out.println("-----EXTRAEMOS LAS BOLAS-----");
		int numRandom =(int)(Math.random()*(14-11+1)+11);
		for (int i = 0; i< numRandom; i++) {
			try {
				System.out.printf("Ha salido la bola: %d%n", bombo2.extraerBola()); 
			} catch (IllegalStateException ex1) {
				System.out.printf("Error: %s%n", ex1.getMessage());
			}
			Utilidades.esperar(1);
		}
		System.out.printf("%n -----MOSTRAMOS LA INFORMACION----- %n");
		System.out.printf("Estado actual del bombo: %s%n", bombo2.toString());
		System.out.printf("Listado de bolas extraidas: %s%n", bombo2.getBolasExtraidas());
		System.out.printf("Bolas extraidas del bombo: %d%n", bombo2.getCantidadBolasExtraidas());
		System.out.printf("Listado de bolas restantes: %s%n", bombo2.getBolasRestantes());
		System.out.printf("Bolas restantes del bombo: %s%n", bombo2.getCantidadBolasRestantes());
	}
}
