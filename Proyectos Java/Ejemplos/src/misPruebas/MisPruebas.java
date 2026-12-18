package misPruebas;

import java.awt.Rectangle;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

public class MisPruebas {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		LocalDate miFecha = LocalDate.of(2000, 10, 04);
		int miMes = 4;
		System.out.println(LocalDate.now().lengthOfMonth());
		DayOfWeek diaSemana = miFecha.getDayOfWeek();
		System.out.println(diaSemana);
		
		
		
	}

}
