//Displaying Fibonacci Sequence using while loop.
public class Fib1
{
	public static void main(String[] args)
	{
		int count=10, x=0, y=1;
		System.out.println("Fibonacci Series of "+count+" numbers:");
		
		int i=1;
		while(i<=count)
		{
			System.out.print(x+" ");
			int sumOfPrevTwo = x+y;
			x=y;
			y=sumOfPrevTwo;
			i++;
		}
	}
}