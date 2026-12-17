package utilizandoObjetos3;

import libtarea3.Bombo;

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// 1. Intento de creación y llenado
		
		//1.1 Valores erroneos
		// 1.1.1
		try {
			Bombo bombo1 = new Bombo(Bombo.MINIMA_CAPACIDAD-1);
			Bombo bombo2 = new Bombo(Bombo.MAXIMA_CAPACIDAD+1);
		} catch (IllegalArgumentException ex1) {
			System.out.printf("Error: %s%n", ex1.getMessage());
		}
		
		// 1.1.2
		try {
			Bombo bombo1 = new Bombo(Bombo.MINIMA_CAPACIDAD-1);
			Bombo bombo2 = new Bombo(Bombo.MAXIMA_CAPACIDAD+1);
		} catch (IllegalArgumentException ex1) {
			System.out.printf("Error: %s%n", ex1.getMessage());
		}
		
		// 1.2
	}
}
