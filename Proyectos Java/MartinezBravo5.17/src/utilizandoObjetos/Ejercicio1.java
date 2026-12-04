package utilizandoObjetos;

import java.time.LocalDate;

import libtarea3.CuentaBancaria;

public class Ejercicio1 {

	public static void main(String[] args) {

		//1.
		CuentaBancaria cuentaPrivada, cuentaConjunta,cuentaFamiliar;
		
		//2.1
		try {
			cuentaPrivada = new CuentaBancaria(300, LocalDate.of(2027, 9, 01));
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
		}
		
		//2.2
		try {
			cuentaPrivada = new CuentaBancaria(-200);
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
		}
		
		//2.3
			cuentaPrivada = new CuentaBancaria(1000.00, LocalDate.of(2021, 7, 01), -200);

		//2.4
		cuentaConjunta = new CuentaBancaria(200, LocalDate.of(2021, 7, 01));
		
		//2.5	

	}

}
