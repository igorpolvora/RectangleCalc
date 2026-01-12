package application;

import java.util.Locale;
import java.util.Scanner;

import entities.Rectangle;


public class Program {
	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		Rectangle rect = new Rectangle();
		
		System.out.println("Enter rectangle widht and height");
		rect.width = sc.nextDouble();
		rect.height = sc.nextDouble();
		
		System.out.printf("Rectangle area: %.4f%n", rect.area());
		System.out.printf("Rectangle perimenter: %.4f%n", rect.perimeter());
		System.out.printf("Rectangle diagonal: %.4f%n", rect.diagonal());
		
		
		sc.close();
	}

}
