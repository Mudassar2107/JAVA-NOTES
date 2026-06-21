//Program to print first N even natural numbers
import java.util.Scanner;
public class Example11
{
	public static void main(String[] args)
	{
	System.out.println("Enter a natural number");
	Scanner scan = new Scanner(System.in);
	int Y = scan.nextInt();
	for(int i=1; i<=Y; i++)
		System.out.print(" "+(2*i));
	}
}