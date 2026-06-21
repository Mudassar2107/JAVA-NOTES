// calculate area of triangle in java 
// with user interaction. program will prompt to enter the
// base width and height of the triangle

import java.util.Scanner;
class Tri
{
	public static void main(String[] args)
	{
		Scanner t = new Scanner(System.in);
		
		System.out.println("Enter the width of the triangle:");
		double base = t.nextDouble();
		
		System.out.println("Enter the height of the triangle:");
		double height = t.nextDouble();
		
		// area = (width*height)/2
		double area = (base*height)/2;
		System.out.println("Area of the triangle is:" +area);
	}
}