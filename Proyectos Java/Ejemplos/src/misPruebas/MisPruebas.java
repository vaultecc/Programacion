package misPruebas;

import java.awt.Rectangle;
import java.util.Scanner;

public class MisPruebas {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		
		double prueba = 12.91;
		prueba = Math.floor(prueba*100)/100;
		
		System.out.println(prueba);
	}

}
