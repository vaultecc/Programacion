package fechas;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Scanner;

public class CalcularDiferenciasEntreHoras {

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
		
		LocalTime hora2 = LocalTime.now().withSecond(0).withNano(0);
		System.out.println(hora2);
		
		Duration diferencia = Duration.between(hora1, hora2);
		System.out.println(diferencia);

	}

}
