//Factorial of a number
import java.util.Scanner;
public class Example15
{
	public static void main(String[] args)
	{
		System.out.println("Enter a number");
		Scanner scan = new Scanner(System.in);
		int F = scan.nextInt();
		int n = 1;
		while(F!=0)
		{
			n=n*F;
			F--;
		}
		System.out.println("Output is: "+n);
	}
}