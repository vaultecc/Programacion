package fechas;

import java.awt.Dimension;
import java.awt.Rectangle;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;

public class JuntarDateyTime {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		LocalTime hora1;
		System.out.println("Introduce la hora");
		int hora = teclado.nextInt();
		System.out.println("Introduce los minutos");
		int minutos = teclado.nextInt();
		
		hora1 = LocalTime.of(hora, minutos);
		System.out.println(hora1);
		
		LocalDate fecha1;
		System.out.println("Introduce un día");
		int dia=teclado.nextInt();
		System.out.println("Introduce un mes");
		int mes =teclado.nextInt();
		System.out.println("Introduce un año");
		int year = teclado.nextInt();
		
		fecha1= LocalDate.of(year, mes, dia);
		System.out.println(fecha1);
		System.out.println();
		
		//Estas son tres formas de crear un objeto LocalDateTime
		LocalDateTime fechayhora = fecha1.atTime(hora1);
		System.out.println(fechayhora);
		
		LocalDateTime fechayhora1 = LocalDateTime.of(year,mes,dia,hora,minutos);
		System.out.println(fechayhora1);
		
		String cadenaFechaHora = "2026-12-02T18:54";
		LocalDateTime fechayhora2 = LocalDateTime.parse(cadenaFechaHora);
		System.out.println(fechayhora2);
	}

}
