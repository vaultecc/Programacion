package trabajandoConObjetos;

import java.time.DateTimeException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio2 {
	
	//Con este método pedimos el año
	public static int pedirYear (Scanner teclado) {
		boolean yearValido = false;
		int year = 0;
		boolean error = false;
		do {
			try {
				System.out.println("Introduce tu año de nacimiento");
				year = teclado.nextInt();
				yearValido = true;
				if (year<1900 || year>LocalDate.now().getYear()) {
					yearValido = false;
					System.out.println("Año no válido");
				}
				error = true;
			} catch (InputMismatchException ex1) {
				System.out.println("Error: " + ex1.getMessage());
				error = false;
				teclado.next();
				System.out.println();
			}
		} while (yearValido == false || error == false);
		return year;
	}
	
	//Con este método pedimos el mes
	public static int pedirMes (Scanner teclado) {
		boolean mesValido = false;
		boolean error = false;
		int mes= 0; 
		do {
			try {
				System.out.println("Introduce tu mes de nacimiento");
				mes = teclado.nextInt();
				mesValido = true;
				if (mes > 12 || mes <1) {
					mesValido=false;
					System.out.println("Mes no válido");
				}
				error = true;
			} catch (InputMismatchException ex1) {
				System.out.println("Error: " + ex1.getMessage());
				error = false;
				teclado.next();
				System.out.println();
			}
		} while (mesValido==false || error == false);
		return mes;
	}
	
	//Con este método pedimos el Dia
	public static int pedirDia (Scanner teclado,int year, int mes) {
		int dia = 0;
		boolean diaValido = false;
		boolean error = false;
		do {
			try {
				System.out.println("Introduce tu día de nacimiento");
				dia = teclado.nextInt();
				LocalDate.of(year, mes, dia);
				error = true;
				diaValido=true;
			} catch (InputMismatchException ex1) {
				System.out.println("Error: " + ex1.getMessage());
				error = false;
				teclado.next();
				System.out.println();
			} catch (DateTimeException ex2) {
				System.out.println("Error: " + ex2.getMessage());
				error = false;
				System.out.println();
			}
		} while (diaValido==false || error == false);
		return dia;
	}
	
	//Con este método devolvemos las veces que ese día se ha repetido
	public static int diaRepetido (DayOfWeek diaSemana,int year, int mes, int dia) {
		int contador =0;
		for (int i = year; i < LocalDate.now().getYear(); i++) {
			try {
				LocalDate anios = LocalDate.of(i, mes, dia);
				DayOfWeek diaDeEseYear = anios.getDayOfWeek();
				if (diaSemana.equals(diaDeEseYear)) {
					contador++;
					DateTimeFormatter formatoEspanol = DateTimeFormatter.ofPattern("dd/MM/yyyy");
					System.out.println(anios.format(formatoEspanol));
				}
			} catch (DateTimeException ex1) {
				System.out.println("Error: " + ex1.getMessage());
			}
		}
		return contador;
	}
	

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		//1 solicitar año.
		
		int year = pedirYear(teclado);
		
		//2 Solicitar mes.
		
		int mes = pedirMes(teclado);
		
		//3 Solicitar día
		
		int dia = pedirDia(teclado, year, mes);
		
		//4
		LocalDate fechaNacimiento = LocalDate.of(year, mes, dia);
		DayOfWeek diaSemana = fechaNacimiento.getDayOfWeek();
		System.out.printf("Veces que tu cumpleaños ha caido en: %s%n" , diaSemana);
		System.out.println("-----------------------------------------------------");
		System.out.println("Veces que coincide el día: " + diaRepetido(diaSemana,year, mes,dia));
		

	}

}
