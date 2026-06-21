//Program to print first N odd natural numbers
import java.util.Scanner;
public class Example9
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a natural number");
		int N = scan.nextInt();
		for(int i=1; i<=N; i++)
			System.out.print(" "+(2*i-1));
	}
}