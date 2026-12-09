package utilizandoObjetos;

import java.time.DateTimeException;
import java.time.LocalDate;

import libtarea3.CuentaBancaria;

public class Ejercicio01 {

	public static void main(String[] args) {

		//1.
		CuentaBancaria cuentaPrivada, cuentaConjunta,cuentaFamiliar;
		
		//2.1
		try {
			cuentaPrivada = new CuentaBancaria(300, LocalDate.of(2027, 9, 01));
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
		} catch (DateTimeException ex2) {
			System.out.println(ex2.getMessage());
		}
		
		//2.2
		try {
			cuentaPrivada = new CuentaBancaria(-200);
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
		}
		
		//2.3
		try {
			cuentaPrivada = new CuentaBancaria(1000.00, LocalDate.of(2021, 7, 01), -200);
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
			cuentaPrivada = new CuentaBancaria();
		}	catch (DateTimeException ex2) {
			System.out.println(ex2.getMessage());
			cuentaPrivada = new CuentaBancaria();
		}
		

		//2.4
		try {
			cuentaConjunta = new CuentaBancaria(200, LocalDate.of(2021, 7, 01));
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
			cuentaConjunta = new CuentaBancaria();
		}	catch (DateTimeException ex2) {
			System.out.println(ex2.getMessage());
			cuentaConjunta = new CuentaBancaria();
		}
		
		//2.5	
		cuentaFamiliar = new CuentaBancaria();
		
		System.out.println();
		
		//3.1
		System.out.printf("El identificador de la cuenta es: %d%n", cuentaPrivada.getId());
		
		//3.2
		System.out.printf("La fecha de creación de la cuenta es:  %s%n" , cuentaPrivada.getFechaCreacion());
		
		//3.3
		System.out.printf("El limite de descubierto de la cuenta es: %.2f%n" , cuentaPrivada.getLimiteDescubierto());
		
		//3.4
		System.out.printf("La cuenta esta embargada? %b%n" , cuentaPrivada.isEmbargada());
		
		//3.5
		System.out.printf("La cuenta está en descubierto?  %b%n" , cuentaPrivada.isDescubierta());
		
		//3.6
		System.out.printf("Número de días abierta la cuenta: %d%n" , cuentaPrivada.getDiasCuenta());
		
		//4.1
		try {
			cuentaFamiliar.ingresar(100);
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
		} catch (IllegalStateException ex2) {
			System.out.println(ex2.getMessage());
		} 
		
		
		//4.2
		try {
			cuentaConjunta.extraer(100);
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
		} catch (IllegalStateException ex2) {
			System.out.println(ex2.getMessage());
		} 
		
		
		//4.3
		try {
			cuentaPrivada.transferir(1100, cuentaFamiliar);	
		} catch (IllegalArgumentException ex1) {
			System.out.println(ex1.getMessage());
		} catch (IllegalStateException ex2) {
			System.out.println(ex2.getMessage());
		} 
		
		
		System.out.println();
		
		//5.1
		System.out.printf("%s%n",cuentaPrivada.toString());
		
		//5.2
		System.out.printf("%s%n",cuentaConjunta.toString());
		
		//5.3
		System.out.printf("%s%n", cuentaFamiliar.toString());
	}

}
