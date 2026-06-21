//  Program to calculate power of a number using while loop.
public class Pwr1
{
	public static void main(String[] args)
	{
		int x = 12;
		int p = 4;
		long n = 1;
		
		int i=p;
		while(i !=0)
		{
			n *= x;
			--i;
		}
		System.out.println(x+"^"+p+" = "+n);
	}
}