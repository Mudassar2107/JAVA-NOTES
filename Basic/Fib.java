//Program to print fibonacci series using for loop.
public class Fib
{
	public static void main(String[] args)
	{
		int count = 7, n1 = 0, n2 = 1;
		System.out.println("Fibonacci Series of "+count+" numbers:");
		
		for(int i=1; i<=count; i++)
		{
			System.out.print(n1+" ");
			
			// on each iteration, we are assingning 2nd number
			// to the first number and assingning the sum of last two
			// numbers to the 2nd number.
			
			int sumOfPrevTwo = n1+n2;
			n1=n2;
			n2=sumOfPrevTwo;
		}
	}
}