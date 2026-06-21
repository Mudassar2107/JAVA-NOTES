// Program 1: Prompting user for entering the side of the square.
import java.util.Scanner;

public class Sqr
{
	public static void main(String[] args)
	{
		System.out.println("Enter Side of Squre:");
		// capture the user's input
		Scanner x = new Scanner(System.in);
		// storing the captured value in a variable 
		double side = x.nextDouble();
		// area of square = side*side
		double area = side*side;
		System.out.println("Area od square is: "+area);
	}
}