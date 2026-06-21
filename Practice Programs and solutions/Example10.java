//Program to print first N natural numbers in reverse order
import java.util.Scanner;
public class Example10
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a natural number");
		int X = sc.nextInt();
		while(X>0)
		{
			System.out.print(" "+X);
			X--;
		}
	}
}