package trabajandoConObjetos;

import libtarea3.Dado;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numCaras=6;//Número de caras que tendran los dados
		long suma=0;
		int ultimoLanzamientoP1,ultimoLanzamientoP2,ultimoLanzamientoP3;
		String ganador="";
		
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
		if (ultimoLanzamientoP1>ultimoLanzamientoP2 && ultimoLanzamientoP1>ultimoLanzamientoP3) {
			ganador= "El ganador es el jugador 1";
		} else if (ultimoLanzamientoP2>ultimoLanzamientoP1 && ultimoLanzamientoP2>ultimoLanzamientoP3) {
			ganador= "El ganador es el jugador 2";
		}  else if (ultimoLanzamientoP3>ultimoLanzamientoP1 && ultimoLanzamientoP3>ultimoLanzamientoP2) {
			ganador= "El ganador es el jugador 3";
		}
		
		System.out.println("---RESULTADOS---");
		//5.1
		System.out.printf("La puntuación max de esta partida es: %d%n",puntuacionMax);
		//5.2
		System.out.println("El resultado de los lanzamientos del jugador1 son: " +jugador1.getSerieHistoricaLanzamientos());
		System.out.println("El resultado de los lanzamientos del jugador2 son: " +jugador2.getSerieHistoricaLanzamientos());
		System.out.println("El resultado de los lanzamientos del jugador3 son: " +jugador3.getSerieHistoricaLanzamientos());
		//5.3
		System.out.printf("La suma de todos los lanzamientos es: %d%n", suma);
		//5.4
		System.out.println(ganador +);

	}

}
