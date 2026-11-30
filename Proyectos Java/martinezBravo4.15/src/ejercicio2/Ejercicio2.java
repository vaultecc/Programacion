/*
 * Objetivo: Un método que recibira 3 valores precio,cantidad,descuento y el método calculara el precio a pagar
 * Autor: Diego Martínez
 * Fecha 30/11/2026
 */
package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {
	//El método para calcular el precio con el descuento
	public static double productosDescuento (double precioSin, int cantidad, int descuento) {
		double sumaPrecioProductos = precioSin * cantidad;
		double descuentoAplicar=  ((double)descuento / 100) * sumaPrecioProductos;
		double precioConDescuento = sumaPrecioProductos - descuentoAplicar;
		return precioConDescuento;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		//Declaramos las variables
		int cantidad;
		double precioSinDescuento;
		double precioUnidad;
		int descuento;
		String nombreProducto;
		//Pedimos los datos por teclado
		System.out.println("Introduce el nombre del producto");
		nombreProducto = teclado.nextLine();
		System.out.println("Introduce el precio por unidad");
		precioUnidad = teclado.nextDouble();
		System.out.println("Introduce la cantidad");
		cantidad = teclado.nextInt();
		System.out.println("Introduce el descuento");
		descuento = teclado.nextInt();
		precioSinDescuento=cantidad*precioUnidad;
		// Mostramos los resultados y el precio con descuento con el método
		System.out.println("Usted ha adquirido " + cantidad + " de productos " + nombreProducto + " a un precio de " + precioUnidad + "€ la unidad");
		System.out.println("El precio a pagar es " + precioSinDescuento + "€ , pero al aplicarle el descuento del " + descuento + "% el precio final a pagar es " + productosDescuento(precioUnidad, cantidad, descuento) + "€");
		
		
		
		
	}
	

}
