import java.util.Scanner;

public class M1
{
	public static void main(String[] args)
	{
		// this reads the input provided by user
		// using kb
		Scanner s = new Scanner(System.in);
		System.out.println("Enter 1st Number: ");
		
		// this method reads the number provided using kb
		double n1 = s.nextDouble();
		
		System.out.println("Enter 2nd number: ");
		double n2 = s.nextDouble();
		
		// closing scanner
		s.close();
		
		// calculating product of two numbers
		double product = n1*n2;
		
		// displaying the multiplication
		System.out.println("Result: "+product);
	}
}