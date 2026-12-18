package utilizandoObjetos3;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio3 {

	public static int comprobarYear (Scanner teclado) {
		int year = 0;
		boolean error = false;
		
		do {
			try {
				error = true;
				System.out.println("Introduce un año (1900-2100)");
				year=teclado.nextInt();
			} catch (InputMismatchException ex1) {
				System.out.printf("Error: %s%n", ex1.getMessage());
				teclado.next();
				System.out.println();
				error = false;
			}
		} while (year < 1900 || year > 2100 || error == false);
		
		return year;
	}
	
	public static int contadorDomingos (int year) {
		int contadorTotal = 0;
		int contadorMes= 0;
		
		LocalDate fecha = LocalDate.of(year, 01, 01);
		
		System.out.printf("CANTIDAD DOMINGOS DEL AÑO %d%n", year);
		System.out.println("----------------------------------------");
		
		for (int i = 1; i<=12; i++) {
			fecha = LocalDate.of(year, i, 01);
			int mesSize = fecha.lengthOfMonth();
			for (int j=1; j<=mesSize; j++) {
				fecha = LocalDate.of(year, i, j);
				DayOfWeek diaSemana = fecha.getDayOfWeek();
				if (diaSemana == DayOfWeek.SUNDAY) {
					contadorTotal++;
					contadorMes++;
				}
			}
			switch (i) {
			case 1:
				System.out.printf("Enero: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 2:
				System.out.printf("Febrero: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 3:
				System.out.printf("Marzo: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 4:
				System.out.printf("Abril: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 5:
				System.out.printf("Mayo: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 6:
				System.out.printf("Junio: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 7:
				System.out.printf("Julio: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 8:
				System.out.printf("Agosto: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 9:
				System.out.printf("Septiembre: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 10:
				System.out.printf("Octubre: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 11:
				System.out.printf("Noviembre: %d%n" ,contadorMes);
				System.out.println();
				break;
			case 12:
				System.out.printf("Diciembre: %d%n" ,contadorMes);
				System.out.println();
				break;
			}
			contadorMes=0;
		}
		System.out.print("Número total de domingos: ");
		return contadorTotal;
	}

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int year = comprobarYear(teclado);
		System.out.println(contadorDomingos(year));

	}

}