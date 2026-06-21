//Program to display the fibonacci series based on the user input.
import java.util.Scanner;
public class Fib2
{
	public static void main(String[] args)
	{
		int count,a=0,b=1;
		System.out.println("How many numbers you want in the sequence:");
		Scanner x = new Scanner(System.in);
		count=x.nextInt();
		x.close();
		System.out.print("Fibonacci Series of "+count+" numbers:");
		
		int i=1;
		while(i<=count)
		{
			System.out.print(a+" ");
			int sumOfPrevTwo=a+b; 
			a=b;
			b=sumOfPrevTwo;
			i++;
		}
	}
}