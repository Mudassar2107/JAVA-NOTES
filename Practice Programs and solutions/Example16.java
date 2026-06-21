//Check prime number
import java.util.Scanner;
public class Example16
{
	public static void main(String[] args)
	{
		System.out.println("Enter a number");
		Scanner scan = new Scanner(System.in);
		int p = scan.nextInt();
		int i;
		for(i=2; i<p; i++)
			if(p%i==0)
			break;
		if(i==p)
			System.out.println("Number is prime");
		else
			System.out.println("Number is not prime");
	}
}