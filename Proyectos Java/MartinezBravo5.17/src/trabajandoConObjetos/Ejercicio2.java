package trabajandoConObjetos;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int dia,mes,year;
		boolean yearValido = true;
		
		//1
		
		try {
			do {
		System.out.println("Introduce tu año de nacimiento");
		year = teclado.nextInt();
		yearValido = true;
		if (year<1900 || year>LocalDate.now().getYear()) yearValido = false;
		} while (yearValido == false);
		} catch (InputMismatchException ex1) {
			System.out.println("Error: " + ex1.getMessage());
		}
		
		
		

	}

}
