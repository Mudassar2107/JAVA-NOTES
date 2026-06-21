//Add two numbers(version 2) (with user input)
import java.util.Scanner;
public class Example2
{
	public static void main(String[] args)
	{
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter two numbers");
		int x = scan.nextInt();
		int y = scan.nextInt();
		int sum = x+y;
		System.out.println("Sum of "+x+ " and "+y+" is :"+sum);
	}
}