//Program to calculate sum of First N even natural numbers
import java.util.Scanner;
public class Example13
{
	public static void main(String[] args)
	{
		System.out.println("Enter a natural number");
		Scanner scan = new Scanner(System.in);
		int K = scan.nextInt();
		int sum = 0,i;
		for(i=1; i<=K; i++)
		{
			sum = sum+(2*i);
		}
		System.out.println("Output is: "+sum);
	}
}