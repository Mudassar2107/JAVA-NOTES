//  Finding Factorial using while loop.
public class Fac1
{
	public static void main(String[] args)
	{
		// we will find the factorial of this number
		int x = 6;
		long fact = 1;
		int i = 1;
		while(i<=x)
		{
			fact = fact * i;
			i++;
		}
		System.out.println("Factorial of "+x+ " is: "+fact);
	}
}