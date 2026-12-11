package utilizandoObjetos;

import libtarea3.Dado;

public class Ejercicio02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//1.1
		System.out.printf("Número de dados creados: %d%n" ,Dado.getNumeroDadosCreados());
		
		//1.2
		System.out.printf("Número de lanzamientos realizados: %d%n" ,Dado.getNumeroLanzamientosGlobal());
		
		//1.3
		System.out.printf("Veces que ha salido las caras 1:%d ,2:%d ,3:%d ,4:%d%n",
				Dado.getNumeroVecesCaraGlobal(1),
				Dado.getNumeroVecesCaraGlobal(2),
				Dado.getNumeroVecesCaraGlobal(3),
				Dado.getNumeroVecesCaraGlobal(4));
		
		System.out.println("----------------------");
		//2.1,2.2,2.3
		Dado [] MisDados= new Dado[10];
		for (int i=0; i<MisDados.length; i++) {
			try {
				MisDados[i]= new Dado((int)(Math.random()*9));
				for (int j=0; j<MisDados[i].getNumeroCaras(); j++) {
					MisDados[i].lanzar();
				}
				System.out.printf("El resultado de los lanzamientos del dado %d es %s%n",i+1,
						MisDados[i].getSerieHistoricaLanzamientos());
				System.out.printf("La suma de todos los resultados del dado %d es de %d%n",i+1,
						MisDados[i].getSumaPuntuacionHistorica());
			} catch (IllegalArgumentException ex1) {
				System.out.printf("%s%n" ,ex1.getMessage());
			}
			System.out.println();
		}
		
		System.out.println("----------------------");
		//3.1
		System.out.printf("Número de dados creados: %d%n" ,Dado.getNumeroDadosCreados());
		//3.2
		System.out.printf("Número de lanzamientos realizados: %d%n" ,Dado.getNumeroLanzamientosGlobal());
		//3.3
		try {
			System.out.printf("Veces que ha salido las caras 1:%d ,2:%d ,3:%d ,4:%d%n",
				Dado.getNumeroVecesCaraGlobal(1),
				Dado.getNumeroVecesCaraGlobal(2),
				Dado.getNumeroVecesCaraGlobal(3),
				Dado.getNumeroVecesCaraGlobal(4));
		} catch (IllegalArgumentException ex1) {
			System.out.println("Error: " + ex1.getMessage());
		}
		
	}

}
