/*
 * Objetivo: Un programa con un método que devuelva si ha pasado la auditoría si cumple las condiciones
 * Fecha: 02/12/2026
 * Autor: Diego Martínez
 */
package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {
	//El método para devolver si cumple las condiciones de la auditoría
	public static boolean auditoriaEmpresa (double salarioJefe, double salarioEncargado, double salarioOficinista,double presupuesto, int numeroOficinistas, boolean proyectosTerminados) {
		double salarioTotalOficiniostas = salarioOficinista* numeroOficinistas ;
		double salariosTotales = salarioEncargado + salarioJefe + salarioTotalOficiniostas;
		if (proyectosTerminados == false) {
			System.out.println("No ha pasado la auditoría ya que no ha terminado los proyectos acordados");
			return false;
		} else if (salariosTotales >20000) {
			System.out.println(" No ha pasado la auditoría ya que el gasto en personal es de " + salariosTotales +  " euros, excede el límite mensual de 20.000 euros");
			return false;
		} else if (presupuesto>100000) {
			System.out.println("No ha pasado la auditoría ya que el presupuesto asignado de " + presupuesto + " excede el límite establecido de 100.000 euros");
			return false;
		} else {
			System.out.println("Enhorabuena!! Ha pasado la auditoría, nos vemos el año que viene");
			return true;
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		String proyectosT;
		boolean proyectosTerminados=true;
		double salarioJefe,salarioEncargado,salarioOficinista;
		int numeroOficinistas;
		double presupuestoEmpresa;
		//Pedimos el dato si la empresa ha terminado los proyectos y lo guardamos en una variable booleana
		do {
			System.out.println("La empresa ha terminado todos los proyectos (Si/No)");
			proyectosT=teclado.next();
		} while (!proyectosT.equalsIgnoreCase("Si") && !proyectosT.equalsIgnoreCase("No"));
		
		if (proyectosT.equalsIgnoreCase("Si")) proyectosTerminados=true;
		 else if (proyectosT.equalsIgnoreCase("No")) proyectosTerminados=false;
		
		//Pedimos los datos por teclado y mostramos el resultado
		System.out.println("Introduce el salario del Jefe");
		salarioJefe=teclado.nextDouble();
		System.out.println("Introduce el salario del encargado");
		salarioEncargado=teclado.nextDouble();
		System.out.println("Introduce el sueldo de todos los oficinistas");
		salarioOficinista = teclado.nextDouble();
		System.out.println("Introduce el número de oficinistas");
		numeroOficinistas = teclado.nextInt();
		System.out.println("Introduce el presupuesto de la empresa");
		presupuestoEmpresa=teclado.nextDouble();
		
		auditoriaEmpresa(salarioJefe, salarioEncargado, salarioOficinista, presupuestoEmpresa, numeroOficinistas, proyectosTerminados);
		teclado.close();
	}

}
