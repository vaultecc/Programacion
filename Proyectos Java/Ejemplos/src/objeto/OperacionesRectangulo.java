package objeto;

import java.awt.Point;
import java.awt.Rectangle;

public class OperacionesRectangulo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle rectangulo1;
		
		rectangulo1 = new Rectangle();
		System.out.println(rectangulo1.toString());
		
		Point punto1;
		punto1 = new Point(5,5);
		Rectangle rectangulo2 = new Rectangle(punto1);
		System.out.println(rectangulo2.toString());
		
		rectangulo1.setSize(5,5);
		System.out.println(rectangulo1.toString());
		
		Rectangle r1 = rectangulo1;
		r1.setSize(5,5);
		
		r1 = rectangulo2;
		r1.setSize(5,5);
		System.out.println(rectangulo1.toString());
		System.out.println(rectangulo2.toString());
		
		
		System.out.println("El area del rectangulo es " + area(r1) + " y el perimetro es " + perimetro(r1));
	
		boolean comparacion = r1.equals(rectangulo2);
		System.out.println(comparacion);
	}
	//Calcular area y perimetro de un rectangulo con metodos
	public static double area (Rectangle miRectangulo) {
		double base = miRectangulo.getWidth();
		double altura = miRectangulo.getHeight();
		return base*altura;	
	}
	
	public static double perimetro (Rectangle miRectangulo) {
		double base = miRectangulo.getWidth();
		double altura = miRectangulo.getHeight();
		return 2*(base+altura);
	}
	
	public static boolean comparacion (Rectangle x, Rectangle y, Rectangle z) {
		if (x.equals(z) && x.equals(y)) {
			return true;
		} else return false;
	}

}
