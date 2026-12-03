package objeto;

import java.awt.Rectangle;

public class ObjetosIguales {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle rectangulo1, rectangulo2, r1, r2, r3;
		
		rectangulo1 = new Rectangle(1,1,5,8);
		rectangulo2= new Rectangle(1,1,5,8);
		
		boolean iguales12 = rectangulo1.equals(rectangulo2);
		System.out.println(iguales12 + " " + rectangulo1+ " " +rectangulo2);
		
		rectangulo1.setLocation(3,0);
		r1 = rectangulo1;
		boolean iguales1r1 = r1.equals(rectangulo1);
		System.out.println(iguales1r1 + " " + r1+ " " +rectangulo1);
		r2 = rectangulo2;
		
		boolean iguales2r1 = r2.equals(r1);
		System.out.println(iguales2r1 + " " + r2+ " " +r1);

	}

}
