//Program to calculate sum of First N natural numbers
import java.util.Scanner;
public class Example12
{
	public static void  main(String[] args)
	{
		System.out.println("Enter a natural number");
		Scanner scan = new Scanner(System.in);
		int Z = scan.nextInt();
		int sum = 0;
		for(int i=1; i<=Z; i++)
			sum = sum+i;
		System.out.println("Output is: "+sum); 
	}
}