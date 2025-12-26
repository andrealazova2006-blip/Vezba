package vezba;

import java.util.Scanner;
	public class Vezba2 {
	    public static void main ( String[] args ) {
	        Vezba zbirni = new Vezba();
	        Scanner t = new Scanner(System.in);
	        
	        
	        System.out.print("Vnesi go prviot broj: ");
	        zbirni.setX(t.nextInt());
	        System.out.print("Vnesi go vtoriot broj: ");
	        zbirni.setY(t.nextInt());
	        zbirni.setZ(zbirni.getX() + zbirni.getY());
	        
	        System.out.println(zbirni.getZ());
	    }
	}

