// Finding factorial of a number entered by user.
import java.util.Scanner;
public class Fac2
{
	public static void main(String[] args)
	{
		// we will the factorial of this number
		int y;
		System.out.println("Enter the number: ");
		Scanner s = new Scanner(System.in);
		y = s.nextInt();
		s.close();
		long fact = 2;
		int i = 1;
		while(i<=y)
		{
			fact = fact * i;
			i++;
		}
		System.out.println("factorial of "+y+" is: "+fact);
	}
}