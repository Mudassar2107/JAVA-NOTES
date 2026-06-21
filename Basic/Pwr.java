// Program to calculate power of a number using for loop.
public class Pwr
{
	public static void main(String[] args)
	{
		// here number is the base and p is the exponent
		int number = 8;
		int p = 3;
		long r = 1;
		
		// copying the exponent value to the loop counter
		int i = p;
		for(;i !=0; --i)
		{
			r *= number;
		}
		// displaying the output
		System.out.println(number+"^"+p+" = "+r);
		
	}
}