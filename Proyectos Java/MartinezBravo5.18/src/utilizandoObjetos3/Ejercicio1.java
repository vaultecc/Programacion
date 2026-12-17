package utilizandoObjetos3;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import libtarea3.Bombilla;
import libtarea3.Utilidades;

public class Ejercicio1 {

	public static void main(String[] args) {

		// 1. Variables de referencia
		Bombilla bombilla1, bombilla2, bombilla3;
		
		// 2. Consultas
		System.out.printf("Número de bombillas creadas: %d%n", Bombilla.getBombillasCreadas());//2.1
		System.out.printf("Bombillas encendidas en este momento el momento: %d%n", Bombilla.getBombillasEncendidas());//2.2
		
		// 3. Instancia de objetos
		System.out.println();
		System.out.println("-----------------------------------");
		// 3.1
		try {
			bombilla1 = new Bombilla(true, 250);
		} catch (IllegalArgumentException ex1) {
			System.out.println("Error: " + ex1.getMessage());
		}
		
		// 3.2 
		try {
			bombilla2 = new Bombilla(5);
		} catch (IllegalArgumentException ex1) {
			System.out.println("Error: " + ex1.getMessage());
		}
		
		// 3.3, 3.4, 3.5
		try {
			bombilla1 = new Bombilla(true, 100);
			bombilla2 = new Bombilla(true);
			bombilla3 = new Bombilla();
		} catch (IllegalArgumentException ex1) {
			System.out.println("Error: " + ex1.getMessage());
			bombilla1 = new Bombilla();
			bombilla2 = new Bombilla();
			bombilla3 = new Bombilla();
		}
		
		// 4. Operaciones con bombillas
		
		// 4.1
		try {
			bombilla1.encender();
		} catch (IllegalStateException ex1) {
			System.out.println("Error: " + ex1.getMessage());
		}
		
		// 4.2
		for (int i = 0; i<6; i++) {
			bombilla1.conmutar();
			Utilidades.esperar(1);
		}
		
		// 4.4, 4.5
		try {
			bombilla2.apagar();
			bombilla3.encender();
		} catch (IllegalStateException ex1) {
			System.out.println("Error: " + ex1.getMessage());
		}
		
		// 5. Obtener información
		System.out.println();
		System.out.println("-----------------------------------");
		System.out.println("Bombilla 1");
		
		// 5.1
		System.out.printf("Potencia: %.2f%n", bombilla1.getPotencia());
		// 5.2
		if (bombilla1.getEstado() == true) System.out.println("Estado: Encendida");
		else System.out.println("Estado: Apagada");
		// 5.3
		DateTimeFormatter miFormato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
		System.out.printf("Ultima vez que se encendio: %s%n" , bombilla1.getUltimaVezEncendida().format(miFormato));
		// 5.4
		System.out.printf("Número de veces encendida: %d%n", bombilla1.getVecesEncendida());
		// 5.5
		System.out.printf("Tiempo que lleva encendida: %.2f%n", bombilla1.getTiempoEncendida());
		// 5.6
		System.out.printf("Potencia consumida: %.2f%n", bombilla1.getPotenciaConsumida());
		
		
		// 6. Consultas globales
		System.out.println();
		System.out.println("-----------------------------------");
		System.out.printf("Número de bombillas creadas: %d%n", Bombilla.getBombillasCreadas());// 6.1
		System.out.printf("Bombillas encendidas en este momento: %d%n", Bombilla.getBombillasEncendidas());// 6.2
		
	}

}
