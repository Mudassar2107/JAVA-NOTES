//Fibonacci Series using recursion in java
public class Example2
{
	static int a=0, b=1, c;
	static void printFib(int i)
	{
		if(i>=1)
		{
			c=a+b;
			System.out.print(" "+c);
			a=b;
			b=c;
			printFib(i-1);
		}
	}
	public static void main(String[] args)
	{
		System.out.print(a+" "+b);
		Example2.printFib(15);
	}
}