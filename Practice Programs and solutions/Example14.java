//Program to calcukate sum of first N odd natural numbers
import java.util.Scanner;
public class Example14
{
	public static void main(String[] args)
	{
		System.out.println("Enter a natural number");
		Scanner scan = new Scanner(System.in);
		int W = scan.nextInt();
		int sum=0 , i;
		for(i=1; i<=W; i++)
		{
			sum = sum+(2*i-1);
		}
		System.out.println("Output is: "+sum);
	}
}