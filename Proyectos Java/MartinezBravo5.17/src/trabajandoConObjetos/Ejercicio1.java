package trabajandoConObjetos;

import libtarea3.Dado;

public class Ejercicio1 {
	//Metodo para saber el jugador ganador
	public static int jugadorGanador(int p1, int p2, int p3) {
		int ganador = 1;
		int puntos = p1;
		if (p2 > puntos) {
			ganador = 2;
			puntos = p2;
		}
		if (p3 > puntos) {
			ganador = 3;
		}
		return ganador;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Variables
		int numCaras=6;//Número de caras que tendran los dados
		long suma=0;
		int ultimoLanzamientoP1,ultimoLanzamientoP2,ultimoLanzamientoP3;
		int lanzamientoGanador;
		
		//1.
		int puntuacionMax= (int)(Math.random()*(60-30+1))+30;
		
		//2
		Dado jugador1 = new Dado();
		try {
			jugador1 = new Dado(numCaras);
		} catch (IllegalArgumentException ex1) {
			System.out.println("Error: "+ex1.getMessage());
		}
		
		Dado jugador2 = new Dado();
		try {
			jugador2 = new Dado(numCaras);
		} catch (IllegalArgumentException ex1) {
			System.out.println("Error: "+ex1.getMessage());
		}
		
		Dado jugador3 = new Dado();
		try {
			jugador3 = new Dado(numCaras);
		} catch (IllegalArgumentException ex1) {
			System.out.println("Error: "+ex1.getMessage());
		}
		
		//3, 3.2
		do {//Lanzan todos los jugadores.
			ultimoLanzamientoP1=jugador1.lanzar();
			ultimoLanzamientoP2=jugador2.lanzar();
			ultimoLanzamientoP3=jugador3.lanzar();
			suma=jugador1.getSumaPuntuacionHistorica()+jugador2.getSumaPuntuacionHistorica()+jugador3.getSumaPuntuacionHistorica();
		} while (suma<puntuacionMax);
		
		//4
		int jugadorGanador = jugadorGanador(ultimoLanzamientoP1, ultimoLanzamientoP2, ultimoLanzamientoP3);
		lanzamientoGanador = Math.max(Math.max(ultimoLanzamientoP1, ultimoLanzamientoP2),ultimoLanzamientoP3);
		
		Dado dadoGanador = jugador1;
		switch (jugadorGanador) {
		case 2:
			dadoGanador = jugador2;
			break;
		case 3:
			dadoGanador = jugador3;
		}
		System.out.println("---RESULTADOS---");
		//5.1
		System.out.printf("La puntuación max de esta partida es: %d%n",puntuacionMax);
		System.out.println();
		//5.2
		System.out.printf("El resultado de los lanzamientos del jugador 1 es: %s%n", jugador1.getSerieHistoricaLanzamientos());
		System.out.printf("El resultado de los lanzamientos del jugador 2 es: %s%n", jugador2.getSerieHistoricaLanzamientos());
		System.out.printf("El resultado de los lanzamientos del jugador 3 es: %s%n", jugador3.getSerieHistoricaLanzamientos());
		//5.3
		System.out.printf("La suma de todos los lanzamientos es: %d%n", suma);
		System.out.println();
		//5.4
		System.out.printf("El jugador ganador es el jugador: %d, La puntuación alcanzada es: %d%n", jugadorGanador, lanzamientoGanador);
		//5.5
		try {
			System.out.printf("La cantidad de veces que ha salido la cara ganadora es %d%n" ,Dado.getNumeroVecesCaraGlobal(lanzamientoGanador));
		} catch (IllegalArgumentException ex1) {
			System.out.println("Error: " + ex1.getMessage());
		}
		//5.6
		System.out.printf("El número de lanzamientos totales es %d%n", Dado.getNumeroLanzamientosGlobal());
		//5.7
		System.out.printf("Serie de lanzamientos del dado ganador %d es: %s", jugadorGanador ,dadoGanador.getSerieHistoricaLanzamientos());
	}

}
