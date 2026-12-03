package excepciones;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;


public class tratarExcepcionesDouble {
	
	public static double pedirDouble (Scanner teclado, String mensaje) {
		double num=0;
		boolean error;
		do {
			try {
				error = false;
				System.out.println(mensaje);
				num = teclado.nextDouble();
			} catch (InputMismatchException ex1) {
				System.out.println("Error eso no es un double");
				teclado.next();
				error = true;
			} catch (NoSuchElementException ex2) {
				System.out.println("Error..");
				error= true;
				break;
			}
		} while (error == true);
		return num;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		String mensaje = "Dame un precio";
		
		System.out.println(pedirDouble(teclado, "hola"));

	}

}
