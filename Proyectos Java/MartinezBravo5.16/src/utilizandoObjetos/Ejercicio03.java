package utilizandoObjetos;

import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio03 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int hora1=0;
		int minuto1=0;
		
		//1
		LocalTime horaInicio = LocalTime.of(8, 00);
		
		//2.2
		boolean comprobadorHora = true;
		do {
			try {
				comprobadorHora = true;
				do {
					System.out.println("Introduce una hora");
					hora1 = teclado.nextInt();
					teclado.nextLine();
				} while (hora1 < 0 || hora1 > 23);
			} catch (InputMismatchException ex1) {
				System.out.println("Valor no válido");
				teclado.nextLine();
				comprobadorHora = false;
			}
		} while (comprobadorHora == false);


		//2.3
		boolean comprobadorMinuto = true;
		do {
			try {
				comprobadorMinuto = true;
				do {
					System.out.println("Introduce un minuto");
					minuto1 = teclado.nextInt();
				} while (minuto1 < 0 || minuto1 > 59);
			} catch (InputMismatchException ex1) {
				System.out.println("Valor no válido");
				teclado.nextLine();
				comprobadorMinuto = false;
			}
		} while (comprobadorMinuto == false);
		
		
		//3
		LocalTime horaIntroducida = LocalTime.of(hora1,minuto1);
		
		//4
		String claseActual= "Clases finalizadas";
		String clasesNoEmpezadas="";
		String clasesFinalizadas="error";
		long minutos;
		boolean clasesFin=false;
		
		if (horaIntroducida.isBefore(horaInicio)) {//4.1
			 minutos = horaIntroducida.until(horaInicio, ChronoUnit.MINUTES);
			 clasesNoEmpezadas = "Quedan " +minutos+ " minutos para que comiencen las clases";
			 clasesFin=false;
			 claseActual= "Las clases aun no empezaron";
		} else if (horaIntroducida.equals(horaInicio) || horaIntroducida.isAfter(horaInicio) && horaIntroducida.isBefore(horaInicio.plusHours(2))) {
			claseActual = "Estamos en clase de Programación";//4.2
		} else if (horaIntroducida.isAfter(horaInicio) && horaIntroducida.isBefore(horaInicio.plusHours(4))) {
			claseActual = "Estamos en clase de Sistemas Informáticos";//4.3
		} else if (horaIntroducida.isAfter(horaInicio) && horaIntroducida.isBefore(horaInicio.plusHours(6))) {
			claseActual = "Estamos en clase de Entornos de Desarrollo";//4.4
		} else if (horaIntroducida.isAfter(horaInicio.plusHours(6)) || horaIntroducida.equals(horaInicio.plusHours(6))) {
			minutos = horaIntroducida.until(horaInicio.plusHours(6), ChronoUnit.MINUTES);//4.5
			clasesFinalizadas= "Las clases terminaron hace "+Math.abs(minutos)+" minutos.";
			clasesFin=true;
		}
		
		System.out.println("--------------------------");
		
		//5.1
		System.out.printf("Hora Actual %s%n",horaIntroducida);
		//5.2
		System.out.println(claseActual);
		if (clasesFin==false) System.out.println(clasesNoEmpezadas);
		else if (clasesFin==true)  System.out.println(clasesFinalizadas);
		
		teclado.close();
	}
}
